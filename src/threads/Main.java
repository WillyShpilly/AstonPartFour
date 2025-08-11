package threads;

import java.util.Scanner;

public class Main {
    private static final String lock = "🔐";
    private static boolean isFirstTurn = true;
    private static volatile boolean onOff = true;

    public static void main(String[] args) throws InterruptedException {
        Thread threadOne = new Thread(()-> func("1"));
        Thread threadTwo = new Thread(()-> func("2"));

        threadOne.start();
        threadTwo.start();

        try (Scanner scanner = new Scanner(System.in)) {
            scanner.nextLine();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            shutdown();
        }
    }

    static void func (String number) {
        while (onOff) {
            synchronized (lock) {
                while (isFirstTurn && number.equals("2") || !isFirstTurn && number.equals("1")) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println(number);
                isFirstTurn = !isFirstTurn;
                lock.notify();
            }
        }
    }

    static void shutdown() {
        onOff = false;
    }
}


