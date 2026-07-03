public class Main {
    public static void main(String[] args) {
        CompositeNotifier notifier = new CompositeNotifier();
        notifier.addChannel(new SmsNotifier());
        notifier.addChannel(new EmailNotifier());
        notifier.addChannel(new PushNotifier());
        notifier.addChannel(new WhatsAppNotifier());

        notifier.send("Your payment of UGX 50,000 was received");
    }
}