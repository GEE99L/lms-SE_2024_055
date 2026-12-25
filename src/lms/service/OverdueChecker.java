package lms.service;

import java.util.function.IntConsumer;

public class OverdueChecker implements Runnable {
    private final LibraryController controller;
    private final IntConsumer onResult;
    private final long intervalMillis;

    public OverdueChecker(LibraryController controller, long intervalMillis, IntConsumer onResult) {
        this.controller = controller;
        this.intervalMillis = intervalMillis;
        this.onResult = onResult;
    }

    public static Thread start(LibraryController controller, long intervalMillis, IntConsumer onResult) {
        Thread t = new Thread(new OverdueChecker(controller, intervalMillis, onResult), "overdue-checker");
        t.setDaemon(true);
        t.start();
        return t;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                onResult.accept(controller.countOverdue());
                Thread.sleep(intervalMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (RuntimeException e) {
                System.err.println("Overdue check failed: " + e.getMessage());
                try {
                    Thread.sleep(intervalMillis);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}
