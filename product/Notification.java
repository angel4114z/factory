package product;

public abstract class Notification {

    protected String message;

    public void setMessage(String message){
        this.message = message;
    };

    public void send(){};

}
