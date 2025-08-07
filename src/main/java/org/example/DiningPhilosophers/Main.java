package org.example.DiningPhilosophers;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        DiningPhilosophers diningPhilosophers = new DiningPhilosophers();
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for (int philosopher = 0; philosopher < 5; philosopher++) {
            final int id = philosopher;
            executorService.submit(() -> {
                try {
                    diningPhilosophers.wantsToEat(
                            id,
                            () -> System.out.println("Philosopher " + id + " picked up left fork (" + Thread.currentThread().getName() + ")"),
                            () -> System.out.println("Philosopher " + id + " picked up right fork (" + Thread.currentThread().getName() + ")"),
                            () -> {
                                System.out.println("Philosopher " + id + " is eating (" + Thread.currentThread().getName() + ")");
                                try {
                                    Thread.sleep(1000); // Simulate eating time
                                } catch (InterruptedException e) {
                                    Thread.currentThread().interrupt();
                                }
                            },
                            () -> System.out.println("Philosopher " + id + " put down left fork (" + Thread.currentThread().getName() + ")"),
                            () -> System.out.println("Philosopher " + id + " put down right fork (" + Thread.currentThread().getName() + ")")
                    );
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executorService.shutdown();
    }
}
