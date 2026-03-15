package org.example;

public class MessageThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is runnig");
    }
}
