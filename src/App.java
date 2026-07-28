public class App {
    public static void main(String[] args) throws Exception {
       // System.out.println("Hello, World!");
    
        // Crear objetos de cada dispositivo
        FocoInteligente foco = new FocoInteligente();
        CamaraSeguridad camara = new CamaraSeguridad();
        ParlanteInteligente parlante = new ParlanteInteligente();
        CamaraConParlante timbre = new CamaraConParlante();

        // Probar el FocoInteligente
        System.out.println("=== Foco Inteligente ===");
        foco.encender();
        foco.apagar();

        // Probar la Camara de Seguridad
        System.out.println("\n=== Camara de Seguridad ===");
        camara.encender();
        camara.transmitirVideo();
        camara.apagar();

        // Probar el Parlante Inteligente
        System.out.println("\n=== Parlante Inteligente ===");
        parlante.encender();
        parlante.reproducirMusica();
        parlante.apagar();

        // Probar la Cámara con Parlante
        System.out.println("\n=== Camara con Parlante ===");
        timbre.encender();
        timbre.transmitirVideo();
        timbre.reproducirMusica();
        timbre.apagar();
    }
}



