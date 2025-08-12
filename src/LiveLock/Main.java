package LiveLock;

public class Main {
    public static void main(String[] args) {
        Car carA = new Car("Машина A");
        Car carB = new Car("Машина B");

        Thread threadOne = new Thread(() -> {
            carA.move();
        });

        Thread threadTwo = new Thread(() -> {
            carB.move();
        });

        threadOne.start();
        threadTwo.start();
    }
}
