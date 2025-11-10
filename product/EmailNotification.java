package product;

public class EmailNotification extends Notification{
    @Override
    public void send(){
        System.out.println("La siguiente notificación será enviada por email: " + this.message);
    }
}
