package marketing;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {
    private int idPlataforma;
    private String nombre;
    private String url;
    private List<Conversion> conversiones = new ArrayList<>();

    public Plataforma(int idPlataforma, String nombre, String url) {
        this.idPlataforma = idPlataforma;
        this.nombre = nombre;
        this.url = url;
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
        return "Plataforma{id=" + idPlataforma + ", nombre='" + nombre + "', url='" + url + "'}";
    }
}
