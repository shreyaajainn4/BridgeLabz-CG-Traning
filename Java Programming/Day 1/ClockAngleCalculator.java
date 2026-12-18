
import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter minute: ");
        int minute = sc.nextInt();

        // Calculate hour hand position
        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        // Calculate minute hand position
        double minuteAngle = minute * 6;

        // Calculate absolute difference
        double angle = Math.abs(hourAngle - minuteAngle);

        // Find smaller angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute
                + " -> " + angle + " degrees");

        sc.close();
    }
}
