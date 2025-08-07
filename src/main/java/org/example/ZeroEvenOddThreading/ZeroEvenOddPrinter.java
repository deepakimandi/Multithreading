//package org.example.ZeroEvenOddThreading;
//
//import java.util.concurrent.Semaphore;
//import java.util.function.IntConsumer;
//
//public class ZeroEvenOddPrinter {
//    private int n;
//    private Semaphore zeroSemaphore;
//    private Semaphore evenSemaphore;
//    private Semaphore oddSemaphore;
//
//    public ZeroEvenOddPrinter(int n) {
//        this.n = n;
//        zeroSemaphore = new Semaphore(1);
//        evenSemaphore = new Semaphore(0);
//        oddSemaphore = new Semaphore(0);
//    }
//
//    public void printZero(IntConsumer printNumber) throws InterruptedException {
//        boolean isOdd = true;
//        for (int i = 1; i <= n; i++) {
//            zeroSemaphore.acquire();
//            printNumber.accept(0);
//            if (isOdd) {
//                oddSemaphore.release();
//            } else {
//                evenSemaphore.release();
//            }
//            isOdd = !isOdd;
//        }
//    }
//
//    public void printEven(IntConsumer printNumber) throws InterruptedException {
//        for (int i = 2; i <= n; i += 2) {
//            evenSemaphore.acquire();
//            printNumber.accept(i);
//            zeroSemaphore.release();
//        }
//    }
//
//    public void printOdd(IntConsumer printNumber) throws InterruptedException {
//        for (int i = 1; i <= n; i += 2) {
//            oddSemaphore.acquire();
//            printNumber.accept(i);
//            zeroSemaphore.release();
//        }
//    }
//}

package org.example.ZeroEvenOddThreading;
import java.util.function.IntConsumer;

public class ZeroEvenOddPrinter {
    private final int n;
    private int state = 0;
    private boolean isOdd = true;

    public ZeroEvenOddPrinter(int n) {
        this.n = n;
    }

    public synchronized void printZero(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            while (state != 0) {
                wait();
            }
            printNumber.accept(0);
            if (!isOdd) {
                state = 2;
            } else {
                state = 1;
            }
            isOdd = !isOdd;
            notifyAll();
        }
    }

    public synchronized void printEven(IntConsumer printNumber) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            while (state != 2) {
                wait();
            }
            printNumber.accept(i);
            state = 0;
            notifyAll();
        }
    }

    public synchronized void printOdd(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            while (state != 1) {
                wait();
            }
            printNumber.accept(i);
            state = 0;
            notifyAll();
        }
    }
}
