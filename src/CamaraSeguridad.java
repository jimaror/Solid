public class CamaraSeguridad implements IConectable, ICamaraStream {

    @Override
    public void encender() {
        // Lógica para encender la cámara de seguridad
        System.out.println("Cámara de seguridad encendida.");
    }

    @Override
    public void apagar() {
        // Lógica para apagar la cámara de seguridad
        System.out.println("Cámara de seguridad apagada.");

    }

    @Override
    public void transmitirVideo() {
        // Lógica para transmitir video en tiempo real desde la cámara de seguridad
        System.out.println("Transmisión de video en tiempo real desde la cámara de seguridad.");
    }

}
