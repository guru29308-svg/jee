import java.util.Random;

class SquareThread implements Runnable {
    int x;
    SquareThread(int x) {
        this.x = x;
    }
    public void run() {
        System.out.println("Thread Name: Square Thread, Square of " + x + " is: " + (x * x));
    }
}

class CubeThread implements Runnable {
    int x;
    CubeThread(int x) {
        this.x = x;
    }
    public void run() {
        System.out.println("Thread Name: Cube Thread, Cube of " + x + " is: " + (x * x * x));
    }
}

class RandomThread implements Runnable {
    Random r = new Random();
    public void run() {
        try {
            // Run only 10 iterations instead of infinite loop
            for (int i = 0; i < 10; i++) {
                int num = r.nextInt(100);
                System.out.println("RandomThread generated number: " + num);

                Thread t2 = new Thread(new SquareThread(num));
                t2.start();

                Thread t3 = new Thread(new CubeThread(num));
                t3.start();

                Thread.sleep(500);
                System.out.println();
            }
        } catch (InterruptedException ex) {
            System.out.println("RandomThread interrupted");
            Thread.currentThread().interrupt(); // restore interrupt flag
        }
    }
}

public class MainThread {
    public static void main(String[] args) {
        RandomThread threadObj = new RandomThread();
        Thread t1 = new Thread(threadObj);
        t1.start();
    }
}