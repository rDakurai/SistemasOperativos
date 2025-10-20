import java.util.LinkedList;

public class BlockingMessageQueue<E> implements Channel<E> {
    private final LinkedList<E> queue = new LinkedList<>();
    private final int capacity;

    public BlockingMessageQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacidad > 0 requerida");
        this.capacity = capacity;
    }

    @Override
    public void send(E item) {
        synchronized (queue) {
            while (queue.size() == capacity) {
                try {
                    queue.wait();
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            queue.addLast(item);
            queue.notifyAll(); // hay al menos un elemento
        }
    }

    @Override
    public E receive() {
        synchronized (queue) {
            while (queue.isEmpty()) {
                try {
                    queue.wait();
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return null;
                }
            }
            E e = queue.removeFirst();
            queue.notifyAll(); // hay hueco disponible
            return e;
        }
    }
}