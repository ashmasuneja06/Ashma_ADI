class Notification {
    void sendNotifications() 
    {
        System.out.println("New Notification!");
    }
}
class Intragram extends Notification {
    void sendNotifications() 
    {
        System.out.println("Instagram: Friend Request Recieved.");
    }
}
public class overriding {
    public static void main(String[] args) 
    {
        Notification notify = new Intragram();
        notify.sendNotifications();
    }
}