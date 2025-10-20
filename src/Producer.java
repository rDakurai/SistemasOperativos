import java.util.Date;

public class Producer implements Runnable {
        private final Channel<Date> mailBox;
        private final int count;
        private final long pauseMs;

        public Producer(Channel<Date> mailBox, int count, long pauseMs) {
            this.mailBox = mailBox;
            this.count = count;
            this.pauseMs = pauseMs;
        }

        @Override
        public void run() {
            for (int i = 1; i <= count; i++) {
                Date message = new Date();
                mailBox.send(message);
                System.out.printf("[%s] Producer -> %s%n", Thread.currentThread().getName(), message);
                try {
                    Thread.sleep(pauseMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }