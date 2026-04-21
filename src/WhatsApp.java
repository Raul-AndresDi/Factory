
public class WhatsApp implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando mensaje por WHATSAPP: " + mensaje);
    }
}