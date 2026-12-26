import java.util.Scanner;

public class ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of units consumed: ");
        int units = sc.nextInt();

        int bill = 0;

        if (units < 0) {
            System.out.println("Error: Units consumed cannot be negative.");
        } else if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        } else if (units <= 300) {
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        } else {
            bill = (100 * 2) + (100 * 3) + (100 * 5) + ((units - 300) * 7);
        }

        if (units >= 0) {
            System.out.printf("Total Electricity Bill: %d\n", bill);
        }
    }
}
