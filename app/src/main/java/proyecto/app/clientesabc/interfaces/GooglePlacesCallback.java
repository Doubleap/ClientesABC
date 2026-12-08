package proyecto.app.clientesabc.interfaces;

import java.util.List;

import proyecto.app.clientesabc.modelos.DireccionGoogle;
import proyecto.app.clientesabc.modelos.GooglePlacePrediction;

public interface GooglePlacesCallback {

    void onAutocomplete(
            List<GooglePlacePrediction> predictions);

    void onDetails(
            DireccionGoogle direccion);

    void onError(
            String error);
}