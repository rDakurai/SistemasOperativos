import java.util.Date;

public class MessagePassingDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Demo 1: Canal NO BLOQUEANTE (receive() devuelve null si vacío) ===");
        Channel<Date> nb = new NonBlockingMessageQueue<>();
        Thread p1 = new Thread(new Producer(nb, 5, 100), "NB-Producer");
        Thread c1 = new Thread(new Consumer(nb, 5, true),  "NB-Consumer");
        p1.start(); c1.start();
        p1.join();  c1.join();

        System.out.println("\n=== Demo 2: Canal BLOQUEANTE y ACOTADO (capacidad=2) ===");
        Channel<Date> bl = new BlockingMessageQueue<>(2);
        Thread p2 = new Thread(new Producer(bl, 5, 100), "BL-Producer");
        Thread c2 = new Thread(new Consumer(bl, 5, false), "BL-Consumer");
        p2.start(); c2.start();
        p2.join();  c2.join();

        System.out.println("\nFin de la demo.");
    }
}
