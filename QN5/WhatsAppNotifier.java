public class WhatsAppNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}
