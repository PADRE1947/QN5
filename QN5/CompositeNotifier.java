import java.util.ArrayList;
import java.util.List;

public class CompositeNotifier implements Notifier {
    private final List<Notifier> channels = new ArrayList<>();

    public void addChannel(Notifier notifier) {
        channels.add(notifier);
    }

    @Override
    public void send(String message) {
        for (Notifier n : channels) {
            n.send(message);
        }
    }
}
