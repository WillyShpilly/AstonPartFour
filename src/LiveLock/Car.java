package LiveLock;

class Car {
    String name;
    boolean canMove;

    Car(String name) {
        this.name = name;
        this.canMove = false;
    }

    void move() {
        while (!canMove) {
            System.out.println(name + ": Ожидаю...");
            yieldToOtherCar();
        }
        System.out.println(name + ": Еду!");
    }

    synchronized void yieldToOtherCar() {
        if (!canMove) {
            System.out.println(name + ": Уступаю дорогу.");
            try {
                wait(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    synchronized void allowMovement() {
        canMove = true;
        notifyAll();
    }
}
