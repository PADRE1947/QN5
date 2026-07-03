public class Notification {
    private final String message;

    public Notification(String message) { // constructor: runs once, at creation
        this.message = message;
        System.out.println("Notification object created");
    }

    public String getMessage() {
        return message;
    }
}
