package org.example.MyReadWriteLock;

public class Main {
    public static void main(String[] args) {
        ReadWriteLock rwLock = new ReadWriteLock();

        Runnable readerTask = () -> {
            try {
                rwLock.lockRead();
                System.out.println(Thread.currentThread().getName() + " Reading...");
                Thread.sleep(3000);
                rwLock.unLockRead();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Runnable writerTask = () -> {
            try {
                rwLock.lockWrite();
                System.out.println(Thread.currentThread().getName() + " Writing...");
                Thread.sleep(3000);
                rwLock.unLockWrite();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        new Thread(readerTask, "Reader-1").start();
        new Thread(readerTask, "Reader-2").start();
        new Thread(writerTask, "Writer-1").start();

    }
}
