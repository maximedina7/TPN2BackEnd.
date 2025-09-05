package comunidad;

import java.util.ArrayList;
import java.util.List;

public class Publicacion {
    private int idPublicacion;
    private String contenido;
    private String fechaPublicacion;
    private Usuario autor;
    private List<Reaccion> reacciones = new ArrayList<>();

    public Publicacion(int idPublicacion, String contenido, String fechaPublicacion, Usuario autor) {
        this.idPublicacion = idPublicacion;
        this.contenido = contenido;
        this.fechaPublicacion = fechaPublicacion;
        this.autor = autor;

        if (autor != null) {
            autor.addPublicacion(this);
        }
    }

    public void addReaccion(Reaccion r) {
        if (r != null) {
            reacciones.add(r);
        }
    }

    public List<Reaccion> getReacciones() {
        return reacciones;
    }

    @Override
    public String toString() {
        return "Publicacion{id=" + idPublicacion +
                ", contenido='" + contenido + '\'' +
                ", fecha='" + fechaPublicacion + '\'' +
                ", autor=" + (autor != null ? autor.getNombreUsuario() : "null") +
                '}';
    }

    public Usuario getAutor() {
        return autor;
    }
}
