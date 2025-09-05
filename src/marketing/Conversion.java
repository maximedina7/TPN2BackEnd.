package marketing;

public class Conversion {
    private int idConversion;
    private String tipoConversion; // "venta" o "registro"
    private double valor;
    private String fechaConversion;
    private Campana campana;
    private Plataforma plataforma;

    public Conversion(int idConversion, String tipoConversion, double valor,
                      String fechaConversion, Campana campana, Plataforma plataforma) {
        this.idConversion = idConversion;
        this.tipoConversion = tipoConversion;
        this.valor = valor;
        this.fechaConversion = fechaConversion;
        this.campana = campana;
        this.plataforma = plataforma;

        // Registrar la conversión en campaña y plataforma
        if (this.campana != null) {
            this.campana.addConversion(this);
        }
        if (this.plataforma != null) {
            this.plataforma.addConversion(this);
        }
    }

    @Override
    public String toString() {
        return "Conversion{id=" + idConversion +
                ", tipo='" + tipoConversion + '\'' +
                ", valor=" + valor +
                ", fecha='" + fechaConversion + '\'' +
                ", campana=" + (campana != null ? campana.toString() : "null") +
                ", plataforma=" + (plataforma != null ? plataforma.toString() : "null") +
                '}';
    }
}
