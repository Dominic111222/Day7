package Threads;

class My extends Thread {
    public void run() {
        System.out.println("Child Thread Running");
    }
}

public class JoinEx {
    public static void main(String[] args) throws InterruptedException {

        My t1 = new My();

        t1.start();

        t1.join();

        System.out.println("Main Thread Running");
    }
}