package org.example.ProducerConsumer;

public class Client {
    public static void main(String[] args) {
        MyBlockingQueue<Integer> myBlockingQueue = new MyBlockingQueue<>(20);
        myBlockingQueue.put(2);
        System.out.println(myBlockingQueue.take());
    }
}
