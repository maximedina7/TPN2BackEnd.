package comunidad;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Comunidad de Videojuegos ===");

        // Crear usuarios
        Usuario user1 = new Usuario(1, "PlayerOne", "2025-01-10");
        Usuario user2 = new Usuario(2, "GamerPro", "2025-02-15");
        Usuario user3 = new Usuario(3, "NoobMaster", "2025-03-05");

        // Crear publicaciones
        Publicacion pub1 = new Publicacion(101, "¡Acabo de pasar el nivel final!", "2025-09-05 12:00", user1);
        Publicacion pub2 = new Publicacion(102, "¿Quién se une a la raid esta noche?", "2025-09-05 13:30", user2);

        // Crear reacciones
        Reaccion r1 = new Reaccion(201, "like", "2025-09-05 12:05", user2, pub1);
        Reaccion r2 = new Reaccion(202, "corazón", "2025-09-05 12:10", user3, pub1);
        Reaccion r3 = new Reaccion(203, "risa", "2025-09-05 13:45", user1, pub2);

        // Mostrar resultados
        System.out.println("\nUsuarios:");
        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user3);

        System.out.println("\nPublicaciones:");
        System.out.println(pub1);
        System.out.println(pub2);

        System.out.println("\nReacciones registradas:");
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        System.out.println("\nTotal reacciones en pub1: " + pub1.getReacciones().size());
        System.out.println("Total reacciones en pub2: " + pub2.getReacciones().size());
    }
}
