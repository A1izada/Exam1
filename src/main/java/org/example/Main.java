package org.example;

public class Main {
    public static void main(String[] args) {
        NumberThread numberTask = new NumberThread();
        Thread t1 = new Thread(numberTask);
        t1.start();

        MessageThread t2 = new MessageThread();
        t2.start();

        MaxAlgorithm algorithm = new MaxAlgorithm();
        algorithm.findMax();

    }
}