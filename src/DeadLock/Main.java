package DeadLock;

public class Main {
    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread threadOne = new Thread(()-> {
            System.out.println(Thread.currentThread().getName() + " start");
            synchronized (lock1) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (lock2) {

                }
            }
            System.out.println(Thread.currentThread().getName() + " finish");
        }, "ThreadOne");

        Thread threadTwo = new Thread(()-> {
            System.out.println(Thread.currentThread().getName() + " start");
            synchronized (lock2) {
                synchronized (lock1) {

                }
            }
            System.out.println(Thread.currentThread().getName() + " finish");
        }, "ThreadTwo");

        threadOne.start();
        threadTwo.start();
    }
}
