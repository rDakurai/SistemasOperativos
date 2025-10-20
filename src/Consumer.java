import java.util.Date;

public class Consumer implements Runnable {
    private final Channel<Date> mailBox;
    private final int expected;     // cuántos mensajes consumir
    private final boolean nonBlockingSpin; // si true, hace sondeo no bloqueante

    public Consumer(Channel<Date> mailBox, int expected, boolean nonBlockingSpin) {
        this.mailBox = mailBox;
        this.expected = expected;
        this.nonBlockingSpin = nonBlockingSpin;
    }

    @Override
    public void run() {
        int got = 0;
        while (got < expected) {
            Date message = mailBox.receive();
            if (message != null) {
                System.out.printf("[%s] Consumer <- %s%n", Thread.currentThread().getName(), message);
                got++;
            } else if (nonBlockingSpin) {
                // no hay mensaje aún: ceder CPU para no quemarla
                try { Thread.sleep(10); } catch (InterruptedException e) { Thread.currentThread().interrupt(); break; }
            }
        }
    }
}