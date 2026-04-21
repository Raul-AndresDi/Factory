
public class Main {
    public static void main(String[] args) {
        Factory fabrica = new Factory();
        
        // Crear y enviar diferentes notificaciones
        Notificacion notificacion1 = fabrica.crearNotificacion("email");
        notificacion1.enviar("Bienvenido a la aplicacion");
        
        Notificacion notificacion2 = fabrica.crearNotificacion("sms");
        notificacion2.enviar("Tu codigo de verificacion es 123456");
        
        Notificacion notificacion3 = fabrica.crearNotificacion("whatsapp");
        notificacion3.enviar("Tu pedido ha sido enviado");
        
        try {
            Notificacion notificacion4 = fabrica.crearNotificacion("telegram");
            notificacion4.enviar("Esto no llegara");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}