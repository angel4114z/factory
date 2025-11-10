import factory.NotificationFactory;
import product.Notification;

public class NotificationCenter {
    NotificationFactory factory;

    public NotificationCenter(NotificationFactory factory){
        this.factory = factory;
    }

    public Notification sendNotification(String type, String message){
        Notification notification;

        notification = factory.createNotification(type);
        
        notification.setMessage(message);
        notification.send();

        return notification;
    }
}
