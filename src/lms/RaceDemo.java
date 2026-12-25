package lms;

public class RaceDemo {
    static volatile int unsafeCount = 0;
    static int safeCount = 0;

    static synchronized void safeIncrement() {
        safeCount++;
    }

    public static void main(String[] args) throws InterruptedException {
        Runnable unsafe = () -> {
            for (int i = 0; i < 1_000_000; i++) unsafeCount++;
        };
        Runnable safe = () -> {
            for (int i = 0; i < 1_000_000; i++) safeIncrement();
        };
        run(unsafe);
        run(safe);
        System.out.println("Expected      : 2000000");
        System.out.println("Unsynchronized: " + unsafeCount + (unsafeCount == 2000000 ? "  (lucky run!)" : "  <-- updates were lost"));
        System.out.println("Synchronized  : " + safeCount);
    }

    private static void run(Runnable task) throws InterruptedException {
        Thread a = new Thread(task);
        Thread b = new Thread(task);
        a.start();
        b.start();
        a.join();
        b.join();
    }
}
