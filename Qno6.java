import java.util.Scanner;

public class CombinedLeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Constraint check for Gregorian Calendar
        if (year < 1582) {
            System.out.println("The LeapYear program only works for years >= 1582.");
        } else {
            System.out.println("--- Method 1: Multiple If-Else Statements ---");
            if (year % 400 == 0) {
                System.out.println("The Year " + year + " is a Leap Year.");
            } else if (year % 100 == 0) {
                System.out.println("The Year " + year + " is not a Leap Year.");
            } else if (year % 4 == 0) {
                System.out.println("The Year " + year + " is a Leap Year.");
            } else {
                System.out.println("The Year " + year + " is not a Leap Year.");
            }

            System.out.println("\n--- Method 2: Single If with Logical Operators ---");
            // Logical: (divisible by 4 AND not 100) OR (divisible by 400)
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("The Year " + year + " is a Leap Year.");
            } else {
                System.out.println("The Year " + year + " is not a Leap Year.");
            }
        }
        input.close();
    }
}