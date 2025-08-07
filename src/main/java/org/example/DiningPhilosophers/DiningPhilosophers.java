package org.example.DiningPhilosophers;

import java.util.concurrent.Semaphore;

public class DiningPhilosophers {
    private Semaphore semaphore;
    private Semaphore[] forkSemaphores;

    public DiningPhilosophers() {
        semaphore = new Semaphore(4);
        forkSemaphores = new Semaphore[5];
        for (int i = 0; i < 5; i++) {
            forkSemaphores[i] = new Semaphore(1);
        }
    }

    public void wantsToEat(int philosoper, Runnable pickLeftFork, Runnable pickRightFork, Runnable eat, Runnable putLeftFork, Runnable putRightFork) throws InterruptedException {
        semaphore.acquire();

        int left = philosoper;
        int right = (philosoper + 1) % 5;

        Semaphore leftForkSemaphore = forkSemaphores[left];
        Semaphore rightForkSemaphore = forkSemaphores[right];

        leftForkSemaphore.acquire();
        rightForkSemaphore.acquire();

        pickLeftFork.run();
        pickRightFork.run();
        eat.run();

        putLeftFork.run();
        leftForkSemaphore.release();

        putRightFork.run();
        rightForkSemaphore.release();

        semaphore.release();
    }
}
