package org.example.MyReadWriteLock;

import java.util.concurrent.Semaphore;

public class ReadWriteLock {
    private int readerCount = 0;
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore writeLock = new Semaphore(1);

    public void lockRead() throws InterruptedException {
        mutex.acquire();
        readerCount++;
        if (readerCount == 1) {
            writeLock.acquire();
        }
        mutex.release();
    }

    public void unLockRead() throws InterruptedException {
        mutex.acquire();
        readerCount--;
        if (readerCount == 1) {
            writeLock.release();
        }
        mutex.release();
    }

    public void lockWrite() throws InterruptedException {
        writeLock.acquire();
    }

    public void unLockWrite() throws InterruptedException {
        writeLock.release();
    }
}
