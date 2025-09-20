import java.util.Date;
import java.text.SimpleDateFormat;

public class DigitalClock extends Thread {

    public void run() {
        try {
            while (true) {
                // Get current time
                Date now = new Date();
                SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");

                // Print time in console
                System.out.print("\rCurrent Time: " + formatter.format(now));

                // Wait for 1 second
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Clock stopped!");
        }
    }

    public static void main(String[] args) {
        DigitalClock clock = new DigitalClock();
        clock.start();
    }
}

