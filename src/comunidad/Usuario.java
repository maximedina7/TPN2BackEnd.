package comunidad;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int idUsuario;
    private String nombreUsuario;
    private String fechaRegistro;
    private List<Publicacion> publicaciones = new ArrayList<>();
    private List<Reaccion> reacciones = new ArrayList<>();

    public Usuario(int idUsuario, String nombreUsuario, String fechaRegistro) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.fechaRegistro = fechaRegistro;
    }

    public void addPublicacion(Publicacion p) {
        if (p != null) {
            publicaciones.add(p);
        }
    }

    public void addReaccion(Reaccion r) {
        if (r != null) {
            reacciones.add(r);
        }
    }

    public List<Publicacion> getPublicaciones() {
        return publicaciones;
    }

    public List<Reaccion> getReacciones() {
        return reacciones;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + idUsuario +
                ", nombre='" + nombreUsuario + '\'' +
                ", fechaRegistro='" + fechaRegistro + '\'' +
                '}';
    }

    public String getNombreUsuario() {
        return "";
    }
}
