import java.util.Random;

public class Car implements Runnable {
    private String name;
    private static final int DISTANCE = 10;
    private static final int STEP = 1;

    public Car(String name) {
        this.name = name;

    }

    @Override
    public void run() {
        int runDistance = 0;
        long startTime = System.currentTimeMillis();
        while (runDistance < DISTANCE) {
            try {
                int speed = (new Random().nextInt(5));
                runDistance += speed;
                String log = "|";
                int percentTravel = (runDistance * 100) / DISTANCE;
                for (int i = 0; i < DISTANCE; i += STEP) {
                    if (percentTravel > i + STEP) {
                        log += "=";
                    } else if (percentTravel >= i && percentTravel < i + STEP) {
                        log += "o";

                    } else {
                        log += "-";
                    }
                }
                log += "|";
                System.out.println("Car" + this.name + ": " + log + " " + Math.min(DISTANCE, runDistance) + "KM");
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                System.out.println("Car" + this.name + " broken...");
                break;

            }

        }
        long endTime = System.currentTimeMillis();

        System.out.println("Car " + this.name + "Finish in" + (endTime - startTime) / 100 + "s");
    }
    public static void main(String[] args) {
        Car cartoyota = new Car("Toyota");
        Car carlexus = new Car("lexus");
        Car carVinfast = new Car("Vinfast");
        Thread thread1 = new Thread(cartoyota);
        Thread thread2 = new Thread(carlexus);
        Thread thread3 = new Thread(carVinfast);
        System.out.println("Distance: 100KM");
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
