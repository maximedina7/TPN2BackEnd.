package comunidad;

public class Reaccion {
    private int idReaccion;
    private String tipoReaccion; // like, corazón, risa
    private String fechaReaccion;
    private Usuario usuario;
    private Publicacion publicacion;

    public Reaccion(int idReaccion, String tipoReaccion, String fechaReaccion,
                    Usuario usuario, Publicacion publicacion) {
        this.idReaccion = idReaccion;
        this.tipoReaccion = tipoReaccion;
        this.fechaReaccion = fechaReaccion;
        this.usuario = usuario;
        this.publicacion = publicacion;

        if (usuario != null) {
            usuario.addReaccion(this);
        }
        if (publicacion != null) {
            publicacion.addReaccion(this);
        }
    }

    @Override
    public String toString() {
        return "Reaccion{id=" + idReaccion +
                ", tipo='" + tipoReaccion + '\'' +
                ", fecha='" + fechaReaccion + '\'' +
                ", usuario=" + (usuario != null ? usuario.toString() : "null") +
                ", publicacion=" + (publicacion != null ? publicacion.toString() : "null") +
                '}';
    }
}
