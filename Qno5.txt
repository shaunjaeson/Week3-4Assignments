import java.util.Scanner;

public class BonusCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your current salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int years = input.nextInt();

        double bonus = 0;

        // Logic: 5% bonus if service > 5 years
        if (years > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Your bonus amount is: " + bonus);
    }
}