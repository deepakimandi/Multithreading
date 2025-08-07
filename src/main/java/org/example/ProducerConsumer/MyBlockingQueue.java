package org.example.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class MyBlockingQueue<E> {
    private Queue<E> queue;
    private int capacity = 16;
    private ReentrantLock lock = new ReentrantLock(true);
    private Condition notFull = lock.newCondition();
    private Condition notEmpty = lock.newCondition();

    MyBlockingQueue(int capacity) {
        queue = new LinkedList<>();
        this.capacity = capacity;
    }

    public void put(E e) {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                notFull.await();
            }
            queue.add(e);
            notEmpty.signalAll();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        } finally {
            lock.unlock();
        }
    }

    public E take() {
        lock.lock();
        try {
            while (queue.size() == 0) {
                notEmpty.await();
            }
            E item = queue.remove();
            notFull.signalAll();
            return item;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }
}

/*** Using Semaphores ***/
//package org.example.ProducerConsumer;
//
//import java.util.LinkedList;
//import java.util.Queue;
//import java.util.concurrent.Semaphore;
//
//public class MyBlockingQueue<E> {
//    private final Queue<E> queue = new LinkedList<>();
//    private final int capacity;
//
//    // Semaphores
//    private final Semaphore items;  // count of available items
//    private final Semaphore spaces; // count of available spaces
//    private final Semaphore mutex = new Semaphore(1); // binary semaphore for mutual exclusion
//
//    public MyBlockingQueue(int capacity) {
//        this.capacity = capacity;
//        this.items = new Semaphore(0);        // initially empty
//        this.spaces = new Semaphore(capacity); // all slots available
//    }
//
//    public void put(E e) throws InterruptedException {
//        spaces.acquire();   // wait for available space
//        mutex.acquire();    // enter critical section
//
//        queue.add(e);
//
//        mutex.release();    // exit critical section
//        items.release();    // signal item available
//    }
//
//    public E take() throws InterruptedException {
//        items.acquire();    // wait for available item
//        mutex.acquire();    // enter critical section
//
//        E item = queue.remove();
//
//        mutex.release();    // exit critical section
//        spaces.release();   // signal space available
//        return item;
//    }
//}


//public class MyBlockingQueue<E> {
//    private Queue<E> queue;
//    private int capacity = 16;
//    private Object notFull = new Object();
//    private Object notEmpty = new Object();
//
//    MyBlockingQueue(int capacity) {
//        queue = new LinkedList<>();
//        this.capacity = capacity;
//    }
//
//    public synchronized void put(E e) {
//        try {
//            while (queue.size() == capacity) {
//                notFull.wait();
//            }
//            queue.add(e);
//            notEmpty.notifyAll();
//        } catch (InterruptedException ex) {
//            throw new RuntimeException(ex);
//        }
//    }
//
//    public synchronized E take() {
//        try {
//            while (queue.size() == 0) {
//                notEmpty.wait();
//            }
//            E item = queue.remove();
//            notFull.notifyAll();
//            return item;
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
