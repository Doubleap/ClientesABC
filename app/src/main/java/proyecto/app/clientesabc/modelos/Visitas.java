package proyecto.app.clientesabc.modelos;

import com.google.gson.annotations.SerializedName;

public class Visitas{
    private String id_formulario;
    private String id_solicitud;
    @SerializedName("W_CTE-VPTYP")
    private String vptyp;
    @SerializedName("W_CTE-KVGR4")
    private String kvgr4;
    @SerializedName("W_CTE-RUTA")
    private String ruta;
    @SerializedName("W_CTE-LUN_DE")
    private String lun_de;
    @SerializedName("W_CTE-LUN_A")
    private String lun_a;
    @SerializedName("W_CTE-MAR_DE")
    private String mar_de;
    @SerializedName("W_CTE-MAR_A")
    private String mar_a;
    @SerializedName("W_CTE-MIER_DE")
    private String mier_de;
    @SerializedName("W_CTE-MIER_A")
    private String mier_a;
    @SerializedName("W_CTE-JUE_DE")
    private String jue_de;
    @SerializedName("W_CTE-JUE_A")
    private String jue_a;
    @SerializedName("W_CTE-VIE_DE")
    private String vie_de;
    @SerializedName("W_CTE-VIE_A")
    private String vie_a;
    @SerializedName("W_CTE-SAB_DE")
    private String sab_de;
    @SerializedName("W_CTE-SAB_A")
    private String sab_a;
    @SerializedName("W_CTE-DOM_DE")
    private String dom_de;
    @SerializedName("W_CTE-DOM_A")
    private String dom_a;
    @SerializedName("W_CTE-F_INI")
    private String f_ini;
    @SerializedName("W_CTE-F_FIN")
    private String f_fin;
    @SerializedName("W_CTE-F_FREC")
    private String f_frec;
    @SerializedName("W_CTE-F_ICO")
    private String f_ico;
    @SerializedName("W_CTE-F_FCO")
    private String f_fco;
    @SerializedName("W_CTE-FCALID")
    private String fcalid;

    public Visitas(){

    }

    public Visitas(String id_formulario, String id_solicitud, String vptyp, String kvgr4, String ruta, String lun_de, String lun_a, String mar_de, String mar_a, String mier_de, String mier_a, String jue_de, String jue_a, String vie_de, String vie_a, String sab_de, String sab_a, String dom_de, String dom_a, String f_ini, String f_fin, String f_frec, String f_ico, String f_fco, String fcalid) {
        this.id_formulario = id_formulario;
        this.id_solicitud = id_solicitud;
        this.vptyp = vptyp;
        this.kvgr4 = kvgr4;
        this.ruta = ruta;
        this.lun_de = lun_de;
        this.lun_a = lun_a;
        this.mar_de = mar_de;
        this.mar_a = mar_a;
        this.mier_de = mier_de;
        this.mier_a = mier_a;
        this.jue_de = jue_de;
        this.jue_a = jue_a;
        this.vie_de = vie_de;
        this.vie_a = vie_a;
        this.sab_de = sab_de;
        this.sab_a = sab_a;
        this.dom_de = dom_de;
        this.dom_a = dom_a;
        this.f_ini = f_ini;
        this.f_fin = f_fin;
        this.f_frec = f_frec;
        this.f_ico = f_ico;
        this.f_fco = f_fco;
        this.fcalid = fcalid;
    }

    public Visitas copy() {
        Visitas copia = new Visitas();

        copia.id_formulario = this.id_formulario;
        copia.id_solicitud = this.id_solicitud;
        copia.vptyp = this.vptyp;
        copia.kvgr4 = this.kvgr4;
        copia.ruta = this.ruta;
        copia.lun_de = this.lun_de;
        copia.lun_a = this.lun_a;
        copia.mar_de = this.mar_de;
        copia.mar_a = this.mar_a;
        copia.mier_de = this.mier_de;
        copia.mier_a = this.mier_a;
        copia.jue_de = this.jue_de;
        copia.jue_a = this.jue_a;
        copia.vie_de = this.vie_de;
        copia.vie_a = this.vie_a;
        copia.sab_de = this.sab_de;
        copia.sab_a = this.sab_a;
        copia.dom_de = this.dom_de;
        copia.dom_a = this.dom_a;
        copia.f_ini = this.f_ini;
        copia.f_fin = this.f_fin;
        copia.f_frec = this.f_frec;
        copia.f_ico = this.f_ico;
        copia.f_fco = this.f_fco;
        copia.fcalid = this.fcalid;

        return copia;
    }

    public String getId_formulario() {
        return id_formulario;
    }

    public void setId_formulario(String id_formulario) {
        this.id_formulario = id_formulario;
    }

    private String getId_solicitud() {
        return id_solicitud;
    }

    public void setId_solicitud(String id_solicitud) {
        this.id_solicitud = id_solicitud;
    }

    public String getVptyp() {
        return vptyp;
    }

    public void setVptyp(String vptyp) {
        this.vptyp = vptyp;
    }

    public String getKvgr4() {
        return kvgr4;
    }

    public void setKvgr4(String kvgr4) {
        this.kvgr4 = kvgr4;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getLun_de() {
        return lun_de;
    }

    public void setLun_de(String lun_de) {
        this.lun_de = lun_de;
    }

    public String getLun_a() {
        return lun_a;
    }

    public void setLun_a(String lun_a) {
        this.lun_a = lun_a;
    }

    public String getMar_de() {
        return mar_de;
    }

    public void setMar_de(String mar_de) {
        this.mar_de = mar_de;
    }

    public String getMar_a() {
        return mar_a;
    }

    public void setMar_a(String mar_a) {
        this.mar_a = mar_a;
    }

    public String getMier_de() {
        return mier_de;
    }

    public void setMier_de(String mier_de) {
        this.mier_de = mier_de;
    }

    public String getMier_a() {
        return mier_a;
    }

    public void setMier_a(String mier_a) {
        this.mier_a = mier_a;
    }

    public String getJue_de() {
        return jue_de;
    }

    public void setJue_de(String jue_de) {
        this.jue_de = jue_de;
    }

    public String getJue_a() {
        return jue_a;
    }

    public void setJue_a(String jue_a) {
        this.jue_a = jue_a;
    }

    public String getVie_de() {
        return vie_de;
    }

    public void setVie_de(String vie_de) {
        this.vie_de = vie_de;
    }

    public String getVie_a() {
        return vie_a;
    }

    public void setVie_a(String vie_a) {
        this.vie_a = vie_a;
    }

    public String getSab_de() {
        return sab_de;
    }

    public void setSab_de(String sab_de) {
        this.sab_de = sab_de;
    }

    public String getSab_a() {
        return sab_a;
    }

    public void setSab_a(String sab_a) {
        this.sab_a = sab_a;
    }

    public String getDom_de() {
        return dom_de;
    }

    public void setDom_de(String dom_de) {
        this.dom_de = dom_de;
    }

    public String getDom_a() {
        return dom_a;
    }

    public void setDom_a(String dom_a) {
        this.dom_a = dom_a;
    }

    public String getF_ini() {
        return f_ini;
    }

    public void setF_ini(String f_ini) {
        this.f_ini = f_ini;
    }

    public String getF_fin() {
        return f_fin;
    }

    public void setF_fin(String f_fin) {
        this.f_fin = f_fin;
    }

    public String getF_frec() {
        return f_frec;
    }

    public void setF_frec(String f_frec) {
        this.f_frec = f_frec;
    }

    public String getF_ico() {
        return f_ico;
    }

    public void setF_ico(String f_ico) {
        this.f_ico = f_ico;
    }

    public String getF_fco() {
        return f_fco;
    }

    public void setF_fco(String f_fco) {
        this.f_fco = f_fco;
    }

    public String getFcalid() {
        return fcalid;
    }

    public void setFcalid(String fcalid) {
        this.fcalid = fcalid;
    }

    public String getValorDiaSegunIndice(int columnIndex){
        String valorCelda = "";
        switch(columnIndex){
            case 0:
                valorCelda = getLun_de();
                break;
            case 1:
                valorCelda = getMar_de();
                break;
            case 2:
                valorCelda = getMier_de();
                break;
            case 3:
                valorCelda = getJue_de();
                break;
            case 4:
                valorCelda = getVie_de();
                break;
            case 5:
                valorCelda = getSab_de();
                break;
            case 6:
                valorCelda = getDom_de();
                break;
        }
        return valorCelda;
    }

    public void setValorDiaSegunIndice(int columnIndex, String valor){
        String valorCelda = "";
        switch(columnIndex){
            case 0:
                setLun_de(valor);
                setLun_a(valor);
                break;
            case 1:
                setMar_de(valor);
                setMar_a(valor);
                break;
            case 2:
                setMier_de(valor);
                setMier_a(valor);
                break;
            case 3:
                setJue_de(valor);
                setJue_a(valor);
                break;
            case 4:
                setVie_de(valor);
                setVie_a(valor);
                break;
            case 5:
                setSab_de(valor);
                setSab_a(valor);
                break;
            case 6:
                setDom_de(valor);
                setDom_a(valor);
                break;
        }
    }

    public String getValueFromColumn(int columnIndex){
        String valorCelda = "";
        switch(columnIndex){
            case 0:
                valorCelda = getId_formulario();
                break;
            case 1:
                valorCelda = getId_solicitud();
                break;
            case 2:
                valorCelda = getVptyp();
                break;
            case 3:
                valorCelda = getKvgr4();
                break;
            case 4:
                valorCelda = getRuta();
                break;
            case 5:
                valorCelda = getFcalid();
                break;
        }
        return valorCelda;
    }

    public void LimpiarDias() {
        this.setLun_a("");
        this.setLun_de("");
        this.setMar_a("");
        this.setMar_de("");
        this.setMier_a("");
        this.setMier_de("");
        this.setJue_a("");
        this.setJue_de("");
        this.setVie_a("");
        this.setVie_de("");
        this.setSab_a("");
        this.setSab_de("");
    }

    public boolean DiferenciaDeDiasDeVisita(Visitas visitasOld) {
        boolean cambio = false;
        if((this.getLun_a().length() == 0 && visitasOld.getLun_a().length() > 0) || (this.getLun_a().length() > 0 && visitasOld.getLun_a().length() == 0))
            cambio = true;
        if((this.getMar_a().length() == 0 && visitasOld.getMar_a().length() > 0) || (this.getMar_a().length() > 0 && visitasOld.getMar_a().length() == 0))
            cambio = true;
        if((this.getMier_a().length() == 0 && visitasOld.getMier_a().length() > 0) || (this.getMier_a().length() > 0 && visitasOld.getMier_a().length() == 0))
            cambio = true;
        if((this.getJue_a().length() == 0 && visitasOld.getJue_a().length() > 0) || (this.getJue_a().length() > 0 && visitasOld.getJue_a().length() == 0))
            cambio = true;
        if((this.getVie_a().length() == 0 && visitasOld.getVie_a().length() > 0) || (this.getVie_a().length() > 0 && visitasOld.getVie_a().length() == 0))
            cambio = true;
        if((this.getSab_a().length() == 0 && visitasOld.getSab_a().length() > 0) || (this.getSab_a().length() > 0 && visitasOld.getSab_a().length() == 0))
            cambio = true;
        if(visitasOld.getDom_a() != null && this.getDom_a() != null) {
            if ((this.getDom_a().length() == 0 && visitasOld.getDom_a().length() > 0) || (this.getDom_a().length() > 0 && visitasOld.getDom_a().length() == 0))
                cambio = true;
        }else{
            if ((visitasOld.getDom_a() == null && this.getDom_a() != null && this.getDom_a().length() > 0) || (this.getDom_a() == null && visitasOld.getDom_a() != null && visitasOld.getDom_a().length() > 0))
                cambio = true;
        }
        return cambio;
    }
}
