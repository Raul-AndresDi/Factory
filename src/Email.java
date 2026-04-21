
public class Email implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando CORREO ELECTRONICO: " + mensaje);
    }
}