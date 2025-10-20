import java.util.concurrent.ConcurrentLinkedQueue;

public class NonBlockingMessageQueue<E> implements Channel<E> {
    
    private final ConcurrentLinkedQueue<E> queue = new ConcurrentLinkedQueue<>();

    @Override
    public void send(E item) {
        queue.add(item);
    }

    @Override
    public E receive() {
        return queue.poll(); // null si vacío
    }
}