package org.example;
public class Main {
    public static void main(String[] args) {
        SimpleBarrier barrier = new SimpleBarrier(3);

        for (int i = 1; i <= 3; i++) {
            Thread thread = new Thread(() -> {
                String name = Thread.currentThread().getName();

                try {
                    System.out.println(name + " подошёл к барьеру");
                    barrier.await();
                    System.out.println(name + " прошёл барьер");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Поток " + i);

            thread.start();
        }
    }

    static class SimpleBarrier {
        private final int required;
        private int arrived;
        SimpleBarrier(int required) {
            if (required < 1) {
                throw new IllegalArgumentException("Нужен хотя бы один поток");
            }
            this.required = required;
        }
        synchronized void await() throws InterruptedException {
            if (arrived == required) {
                return;
            }
            arrived++;
            if (arrived == required) {
                notifyAll();
                return;
            }
            while (arrived < required) {
                wait();
            }
        }
    }
}