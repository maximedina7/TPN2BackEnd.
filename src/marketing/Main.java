package marketing;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Gestión de Campañas de Marketing Digital ===");

        Campana campana1 = new Campana(1, "Lanzamiento Producto X", 5000.00, "2025-09-01");
        Plataforma googleAds = new Plataforma(1, "Google Ads", "https://ads.google.com");
        Plataforma metaAds = new Plataforma(2, "Meta Ads", "https://business.facebook.com");

        Conversion conv1 = new Conversion(101, "venta", 120.50, "2025-09-03 10:15", campana1, googleAds);
        Conversion conv2 = new Conversion(102, "registro", 0, "2025-09-03 12:30", campana1, metaAds);

        System.out.println(campana1);
        System.out.println(googleAds);
        System.out.println(metaAds);

        System.out.println("\n=== Conversiones registradas ===");
        System.out.println(conv1);
        System.out.println(conv2);

        System.out.println("\nTotal conversiones en campaña: " + campana1.getConversiones().size());
        System.out.println("Total conversiones en Google Ads: " + googleAds.getConversiones().size());
        System.out.println("Total conversiones en Meta Ads: " + metaAds.getConversiones().size());
    }
}
