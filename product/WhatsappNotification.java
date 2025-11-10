package product;

public class WhatsappNotification extends Notification{
    @Override
    public void send(){
        System.out.println("La siguiente notificación será enviada por Whatsapp: " + this.message);
    }
}
