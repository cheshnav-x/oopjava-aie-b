import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int a = sc.nextInt();

        System.out.print("Enter second integer: ");
        int b = sc.nextInt();

        System.out.print("Enter third integer: ");
        int c = sc.nextInt();

        if (a == b && b == c) {
            System.out.println("All three numbers are equal (" + a + ").");
        } else {
            if (a == b) {
                System.out.println("First and second numbers are equal (" + a + ").");
            } else if (b == c) {
                System.out.println("Second and third numbers are equal (" + b + ").");
            } else if (a == c) {
                System.out.println("First and third numbers are equal (" + a + ").");
            }

            if (a >= b) {
                if (a >= c) {
                    System.out.println("The largest number is: " + a);
                } else {
                    System.out.println("The largest number is: " + c);
                }
            } else {
                if (b >= c) {
                    System.out.println("The largest number is: " + b);
                } else {
                    System.out.println("The largest number is: " + c);
                }
            }
        }

        sc.close();
    }
}
