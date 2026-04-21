public class Factory {
    
    public Notificacion crearNotificacion(String tipo) {
        if (tipo == null) {
            return null;
        }
        switch (tipo.toLowerCase()) {
            case "email":
            case "correo":
                return new Email();
            case "sms":
                return new SMS();
            case "whatsapp":
                return new WhatsApp();
            default:
                throw new IllegalArgumentException("Tipo de notificacion no soportado: " + tipo);
        }
    }
}