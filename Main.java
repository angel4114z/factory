import factory.NotificationFactory;

public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();
        NotificationCenter center = new NotificationCenter(factory);

        String type;
        String message;

        type = "SMS";
        message = "Usted se ha ganado un carro 0km 2025 gratis!!!!";
        center.sendNotification(type, message);
        type = "Email";
        message = "Usted tiene una multa por exeso de velocidad";
        center.sendNotification(type, message);
        type = "Whatsapp";
        message = "Hola perdido";
        center.sendNotification(type, message);
    }
}
