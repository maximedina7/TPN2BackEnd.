package marketing;

import java.util.ArrayList;
import java.util.List;

public class Campana {
    private int idCampana;
    private String nombre;
    private double presupuesto;
    private String fechaInicio;
    private List<Conversion> conversiones = new ArrayList<>();

    public Campana(int idCampana, String nombre, double presupuesto, String fechaInicio) {
        this.idCampana = idCampana;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.fechaInicio = fechaInicio;
    }

    public void addConversion(Conversion conversion) {
        if (conversion != null) {
            conversiones.add(conversion);
        }
    }

    public List<Conversion> getConversiones() {
        return conversiones;
    }

    @Override
    public String toString() {
        return "Campana{id=" + idCampana + ", nombre='" + nombre + "', presupuesto=" + presupuesto +
                ", fechaInicio='" + fechaInicio + "'}";
    }
}
