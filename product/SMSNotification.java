package product;

public class SMSNotification extends Notification{
    @Override
    public void send(){
        System.out.println("La siguiente notificación será enviada por SMS: " + this.message);
    }
    
}
