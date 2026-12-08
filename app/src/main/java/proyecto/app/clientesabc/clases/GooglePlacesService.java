package proyecto.app.clientesabc.clases;

import static proyecto.app.clientesabc.BuildConfig.GOOGLE_PLACES_API_KEY;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import proyecto.app.clientesabc.VariablesGlobales;
import proyecto.app.clientesabc.interfaces.GooglePlacesCallback;
import proyecto.app.clientesabc.modelos.DireccionGoogle;
import proyecto.app.clientesabc.modelos.GooglePlacePrediction;

public class GooglePlacesService {

    private static final OkHttpClient client =
            new OkHttpClient();

    private static final MediaType JSON =
            MediaType.parse("application/json; charset=utf-8");

    public static String newSession() {
        return UUID.randomUUID().toString();
    }

    public static void autocomplete(
            String input,
            String sessionToken,
            String countryCode,
            String languageCode,
            GooglePlacesCallback callback) {

        if (input == null ||
                input.trim().isEmpty()) {

            callback.onAutocomplete(
                    new ArrayList<GooglePlacePrediction>());

            return;
        }

        try {

            JSONObject requestJson =
                    new JSONObject();

            requestJson.put(
                    "input",
                    input);

            if (sessionToken != null &&
                    !sessionToken.trim().isEmpty()) {

                requestJson.put(
                        "sessionToken",
                        sessionToken);
            }

            if (languageCode != null &&
                    !languageCode.trim().isEmpty()) {

                requestJson.put(
                        "languageCode",
                        languageCode);
            }

            requestJson.put(
                    "includeQueryPredictions",
                    false);

            if (countryCode != null &&
                    !countryCode.trim().isEmpty()) {

                JSONArray regionCodes =
                        new JSONArray();

                regionCodes.put(
                        countryCode.toLowerCase());

                requestJson.put(
                        "includedRegionCodes",
                        regionCodes);
            }

            RequestBody body =
                    RequestBody.create(
                            JSON,
                            requestJson.toString());

            String url = VariablesGlobales.getUrlGooglePlaces();

            Request request =
                    new Request.Builder()
                            .url(
                                    url +
                                            "places:autocomplete")
                            .post(body)
                            .addHeader(
                                    "X-Goog-Api-Key",
                                    VariablesGlobales.getGooglePlacesApiKey())
                            .addHeader(
                                    "X-Goog-FieldMask",
                                    "suggestions.placePrediction.placeId," +
                                            "suggestions.placePrediction.text," +
                                            "suggestions.placePrediction.structuredFormat," +
                                            "suggestions.placePrediction.types," +
                                            "suggestions.placePrediction.distanceMeters")
                            .build();

            client.newCall(request)
                    .enqueue(new Callback() {

                        @Override
                        public void onFailure(
                                Call call,
                                IOException e) {

                            Log.e(
                                    "GOOGLE_PLACES",
                                    "Autocomplete error",
                                    e);

                            callback.onError(
                                    "No se pudo consultar Google Places");
                        }

                        @Override
                        public void onResponse(
                                Call call,
                                Response response)
                                throws IOException {

                            String responseBody =
                                    response.body() != null
                                            ? response.body().string()
                                            : "";

                            Log.d(
                                    "GOOGLE_PLACES",
                                    "AUTOCOMPLETE HTTP: " +
                                            response.code());

                            Log.d(
                                    "GOOGLE_PLACES",
                                    "AUTOCOMPLETE BODY: " +
                                            responseBody);

                            if (!response.isSuccessful()) {

                                callback.onError(
                                        "Error consultando Google Places");

                                return;
                            }

                            try {

                                JSONObject data =
                                        new JSONObject(
                                                responseBody);

                                List<GooglePlacePrediction>
                                        predictions =
                                        parsePredictions(data);

                                callback.onAutocomplete(
                                        predictions);

                            } catch (Exception e) {

                                Log.e(
                                        "GOOGLE_PLACES",
                                        "Error procesando autocomplete",
                                        e);

                                callback.onError(
                                        "Error procesando respuesta de Google Places");
                            }
                        }
                    });

        } catch (Exception e) {

            Log.e(
                    "GOOGLE_PLACES",
                    "Error creando request",
                    e);

            callback.onError(
                    "Error consultando Google Places");
        }
    }

    public static void getDetails(
            String placeId,
            String sessionToken,
            String languageCode,
            String regionCode,
            GooglePlacesCallback callback) {

        if (placeId == null ||
                placeId.trim().isEmpty()) {

            callback.onError(
                    "Place ID requerido");

            return;
        }

        try {

            StringBuilder url =
                    new StringBuilder();

            url.append(
                    VariablesGlobales
                            .getUrlGooglePlaces());

            url.append("places/");

            url.append(
                    java.net.URLEncoder.encode(
                            placeId,
                            "UTF-8"));

            List<String> parameters =
                    new ArrayList<>();

            if (sessionToken != null &&
                    !sessionToken.trim().isEmpty()) {

                parameters.add(
                        "sessionToken=" +
                                java.net.URLEncoder.encode(
                                        sessionToken,
                                        "UTF-8"));
            }

            if (languageCode != null &&
                    !languageCode.trim().isEmpty()) {

                parameters.add(
                        "languageCode=" +
                                java.net.URLEncoder.encode(
                                        languageCode,
                                        "UTF-8"));
            }

            if (regionCode != null &&
                    !regionCode.trim().isEmpty()) {

                parameters.add(
                        "regionCode=" +
                                java.net.URLEncoder.encode(
                                        regionCode,
                                        "UTF-8"));
            }

            if (!parameters.isEmpty()) {

                url.append("?");

                for (int i = 0;
                     i < parameters.size();
                     i++) {

                    if (i > 0) {
                        url.append("&");
                    }

                    url.append(
                            parameters.get(i));
                }
            }

            Request request =
                    new Request.Builder()
                            .url(
                                    url.toString())
                            .get()
                            .addHeader(
                                    "X-Goog-Api-Key",
                                    VariablesGlobales.getGooglePlacesApiKey())
                            .addHeader(
                                    "X-Goog-FieldMask",
                                    "id," +
                                            "formattedAddress," +
                                            "shortFormattedAddress," +
                                            "postalAddress," +
                                            "addressComponents," +
                                            "location," +
                                            "viewport," +
                                            "types")
                            .build();

            client.newCall(request)
                    .enqueue(new Callback() {

                        @Override
                        public void onFailure(
                                Call call,
                                IOException e) {

                            Log.e(
                                    "GOOGLE_PLACES",
                                    "Details error",
                                    e);

                            callback.onError(
                                    "No se pudo consultar detalle de dirección");
                        }

                        @Override
                        public void onResponse(
                                Call call,
                                Response response)
                                throws IOException {

                            String responseBody =
                                    response.body() != null
                                            ? response.body().string()
                                            : "";

                            Log.d(
                                    "GOOGLE_PLACES",
                                    "DETAILS HTTP: " +
                                            response.code());

                            Log.d(
                                    "GOOGLE_PLACES",
                                    "DETAILS BODY: " +
                                            responseBody);

                            if (!response.isSuccessful()) {

                                callback.onError(
                                        "Error consultando detalle de dirección");

                                return;
                            }

                            try {

                                JSONObject data =
                                        new JSONObject(
                                                responseBody);

                                DireccionGoogle direccion =
                                        parseDireccion(data);

                                callback.onDetails(
                                        direccion);

                            } catch (Exception e) {

                                Log.e(
                                        "GOOGLE_PLACES",
                                        "Error procesando details",
                                        e);

                                callback.onError(
                                        "Error procesando detalle de dirección");
                            }
                        }
                    });

        } catch (Exception e) {

            Log.e(
                    "GOOGLE_PLACES",
                    "Error creando details request",
                    e);

            callback.onError(
                    "Error consultando detalle de dirección");
        }
    }

    private static List<GooglePlacePrediction>
    parsePredictions(JSONObject data) {

        List<GooglePlacePrediction>
                predictions =
                new ArrayList<>();

        JSONArray suggestions =
                data.optJSONArray(
                        "suggestions");

        if (suggestions == null) {
            return predictions;
        }

        for (int i = 0;
             i < suggestions.length();
             i++) {

            JSONObject suggestion =
                    suggestions.optJSONObject(i);

            if (suggestion == null) {
                continue;
            }

            JSONObject prediction =
                    suggestion.optJSONObject(
                            "placePrediction");

            if (prediction == null) {
                continue;
            }

            GooglePlacePrediction item =
                    new GooglePlacePrediction();

            item.placeId =
                    prediction.optString(
                            "placeId",
                            "");

            JSONObject text =
                    prediction.optJSONObject(
                            "text");

            if (text != null) {

                item.description =
                        text.optString(
                                "text",
                                "");
            }

            JSONObject structuredFormat =
                    prediction.optJSONObject(
                            "structuredFormat");

            if (structuredFormat != null) {

                JSONObject mainText =
                        structuredFormat.optJSONObject(
                                "mainText");

                if (mainText != null) {

                    item.mainText =
                            mainText.optString(
                                    "text",
                                    "");
                }

                JSONObject secondaryText =
                        structuredFormat.optJSONObject(
                                "secondaryText");

                if (secondaryText != null) {

                    item.secondaryText =
                            secondaryText.optString(
                                    "text",
                                    "");
                }
            }

            JSONArray types =
                    prediction.optJSONArray(
                            "types");

            if (types != null) {

                item.types =
                        new ArrayList<>();

                for (int j = 0;
                     j < types.length();
                     j++) {

                    item.types.add(
                            types.optString(j));
                }
            }

            if (prediction.has(
                    "distanceMeters")) {

                item.distanceMeters =
                        prediction.optDouble(
                                "distanceMeters");
            }

            predictions.add(item);
        }

        return predictions;
    }

    private static DireccionGoogle
    parseDireccion(JSONObject detail) {

        DireccionGoogle direccion =
                new DireccionGoogle();

        direccion.placeId =
                detail.optString(
                        "id",
                        "");

        direccion.direccion =
                detail.optString(
                        "formattedAddress",
                        "");

        JSONObject location =
                detail.optJSONObject(
                        "location");

        if (location != null) {

            direccion.latitud =
                    location.optDouble(
                            "latitude",
                            0);

            direccion.longitud =
                    location.optDouble(
                            "longitude",
                            0);
        }

        JSONArray types =
                detail.optJSONArray(
                        "types");

        if (types != null) {

            direccion.tipos =
                    new ArrayList<>();

            for (int i = 0;
                 i < types.length();
                 i++) {

                direccion.tipos.add(
                        types.optString(i));
            }
        }

        JSONArray components =
                detail.optJSONArray(
                        "addressComponents");

        if (components != null) {

            for (int i = 0;
                 i < components.length();
                 i++) {

                JSONObject component =
                        components.optJSONObject(i);

                if (component == null) {
                    continue;
                }

                JSONArray componentTypes =
                        component.optJSONArray(
                                "types");

                if (componentTypes == null) {
                    continue;
                }

                String longText =
                        component.optString(
                                "longText",
                                "");

                if (contains(
                        componentTypes,
                        "country")) {

                    direccion.pais =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "administrative_area_level_1")) {

                    direccion.departamento =
                            longText;

                    direccion.codigoDepartamento =
                            obtenerCodigoDepartamento(
                                    longText);
                }

                if (contains(
                        componentTypes,
                        "administrative_area_level_2")) {

                    direccion.municipio =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "locality")) {

                    direccion.localidad =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "postal_code")) {

                    direccion.codigoPostal =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "route")) {

                    direccion.calle =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "street_number")) {

                    direccion.numeroPuerta =
                            longText;
                }

                if (contains(
                        componentTypes,
                        "sublocality") ||
                        contains(
                                componentTypes,
                                "sublocality_level_1")) {

                    direccion.barrioZona =
                            longText;
                }
            }
        }

        if ((direccion.codigoPostal == null ||
                direccion.codigoPostal.trim().isEmpty()) &&
                detail.optJSONObject(
                        "postalAddress") != null) {

            JSONObject postalAddress =
                    detail.optJSONObject(
                            "postalAddress");

            direccion.codigoPostal =
                    postalAddress.optString(
                            "postalCode",
                            "");
        }

        return direccion;
    }

    private static boolean contains(
            JSONArray array,
            String value) {

        for (int i = 0;
             i < array.length();
             i++) {

            if (value.equals(
                    array.optString(i))) {

                return true;
            }
        }

        return false;
    }

    private static String normalizarDepartamento(
            String departamento) {

        if (departamento == null ||
                departamento.trim().isEmpty()) {

            return null;
        }

        String nombre =
                departamento
                        .trim()
                        .toUpperCase();

        nombre =
                nombre
                        .replace(
                                "DEPARTMENT OF ",
                                "")
                        .replace(
                                "DEPARTMENT DE ",
                                "")
                        .replace(
                                "DEPARTMENT ",
                                "")
                        .replace(
                                "DEPARTAMENTO DE ",
                                "")
                        .replace(
                                "DEPARTAMENTO ",
                                "")
                        .trim();

        if (nombre.endsWith(
                " DEPARTMENT")) {

            nombre =
                    nombre.substring(
                            0,
                            nombre.length() -
                                    " DEPARTMENT".length())
                            .trim();
        }

        return nombre;
    }

    private static String obtenerCodigoDepartamento(
            String departamento) {

        String nombre =
                normalizarDepartamento(
                        departamento);

        if (nombre == null ||
                nombre.isEmpty()) {

            return null;
        }

        switch (nombre) {

            case "MONTEVIDEO":
                return "001";

            case "MALDONADO":
                return "002";

            case "CANELONES":
                return "003";

            case "LAVALLEJA":
                return "004";

            case "FLORIDA":
                return "005";

            case "SAN JOSE":
            case "SAN JOSÉ":
                return "006";

            case "COLONIA":
                return "007";

            case "FLORES":
                return "008";

            case "PAYSANDU":
            case "PAYSANDÚ":
                return "009";

            case "SALTO":
                return "010";

            case "RIO NEGRO":
            case "RÍO NEGRO":
                return "011";

            case "SORIANO":
                return "012";

            case "DURAZNO":
                return "013";

            case "TACUAREMBO":
            case "TACUAREMBÓ":
                return "014";

            case "RIVERA":
                return "015";

            case "ARTIGAS":
                return "016";

            case "ROCHA":
                return "017";

            case "CERRO LARGO":
                return "018";

            case "TREINTA Y TRES":
                return "019";

            default:
                return null;
        }
    }
}