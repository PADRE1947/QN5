import java.util.ArrayList;
import java.util.List;

public interface Notifier {
    void send(String message);
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class PushNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending Push: " + message);
    }
}

class WhatsAppNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}

class CompositeNotifier implements Notifier {
    private final List<Notifier> channels = new ArrayList<>();

    public void addChannel(Notifier notifier) {
        channels.add(notifier);
    }

    @Override
    public void send(String message) {
        for (Notifier n : channels) {
            n.send(message); // polymorphic call -- each channel sends its own way
        }
    }
}