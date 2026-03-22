package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Worker2 implements Runnable {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " Started");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + " Finished");
    }
}

public class ExecutorServiceDemo {

    public static void main(String[] args) {

        ExecutorService executor1 = Executors.newFixedThreadPool(10);

        executor1.submit(new Worker2());

        executor1.shutdown();
    }
}