import java.util.Scanner;

public class LargestCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter number1: ");
        int n1 = input.nextInt();
        System.out.print("Enter number2: ");
        int n2 = input.nextInt();
        System.out.print("Enter number3: ");
        int n3 = input.nextInt();
        
        // Logical comparisons
        boolean firstLargest = (n1 >= n2 && n1 >= n3);
        boolean secondLargest = (n2 >= n1 && n2 >= n3);
        boolean thirdLargest = (n3 >= n1 && n3 >= n2);
        
        System.out.println("Is the first number the largest? " + firstLargest);
        System.out.println("Is the second number the largest? " + secondLargest);
        System.out.println("Is the third number the largest? " + third_largest);
    }
}