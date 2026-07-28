public class CamaraConParlante implements IConectable, ICamaraStream, IReproductorAudio {

    @Override
    public void encender() {
        System.out.println("Camara con parlante encendida.");
    }

    @Override
    public void apagar() {
        System.out.println("Camara con parlante apagada.");
    }

    @Override
    public void transmitirVideo() {
        System.out.println("Transmisión de video en tiempo real activada.");
    }

    @Override
    public void reproducirMusica() {
        System.out.println("Reproducción de música en tiempo real activada.");
    }

}
