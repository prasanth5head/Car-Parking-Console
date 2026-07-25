import java.util.LinkedList;
import java.util.Queue;

public class ParkingSystem {
    private static final Queue<String> queue = new LinkedList<>();
    private static final int CAPACITY = 5;

    public static final Runnable Producer = new Runnable() {
        @Override
        public void run() {
            while (true) {
                synchronized (queue) {
                    while (queue.size() < CAPACITY) {
                        String car = "Car" + (queue.size() + 1);
                        queue.add(car);
                        System.out.println("[PRODUCER] Added " + car + " to Parking... (Occupancy: " + queue.size()
                                + "/" + CAPACITY + ")");
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException e) {
                            System.err.println("Producer thread interrupted: " + e.getMessage());
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("----------------------------------------------");
                    System.out.println("[SYSTEM] Parking Area Filled... Notifying Consumer.");
                    System.out.println("----------------------------------------------");
                    queue.notifyAll();
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        System.err.println("Producer thread interrupted: " + e.getMessage());
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }
    };

    public static final Runnable Consumer = new Runnable() {
        @Override
        public void run() {
            while (true) {
                synchronized (queue) {
                    while (queue.size() < CAPACITY) {
                        try {
                            queue.wait();
                        } catch (InterruptedException e) {
                            System.err.println("Consumer thread interrupted: " + e.getMessage());
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    while (!queue.isEmpty()) {
                        String car = queue.remove();
                        System.out.println("[CONSUMER] Removed " + car + " from Parking... (Remaining: " + queue.size()
                                + "/" + CAPACITY + ")");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            System.err.println("Consumer thread interrupted: " + e.getMessage());
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("----------------------------------------------");
                    System.out.println("[SYSTEM] Parking Area Empty... Notifying Producer.");
                    System.out.println("----------------------------------------------");
                    queue.notifyAll();
                }
            }
        }
    };
}
