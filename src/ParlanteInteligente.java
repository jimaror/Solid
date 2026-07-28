public class ParlanteInteligente implements IConectable, IReproductorAudio {

    @Override
    public void encender() {
        System.out.println("Parlante inteligente encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("Parlante inteligente apagado.");
    }

    @Override
    public void reproducirMusica() {
        System.out.println("Reproduciendo música en el parlante inteligente.");
    }

}
