import java.util.Scanner;

public class ShoppingDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter purchase amount: ");
        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
        } else {
            double discountPercent;

            if (amount < 1000) {
                discountPercent = 0.0;
            } else if (amount <= 4999) {
                discountPercent = 5.0;
            } else if (amount <= 9999) {
                discountPercent = 10.0;
            } else {
                discountPercent = 15.0;
            }

            double discountAmount = (amount * discountPercent) / 100.0;
            double finalAmount = amount - discountAmount;

            System.out.printf("Original Purchase Amount: %.2f\n", amount);
            System.out.printf("Discount Percentage: %.2f\n", discountPercent);
            System.out.printf("Discount Amount: %.2f\n", discountAmount);
            System.out.printf("Final Payable Amount: %.2f\n", finalAmount);
        }
    }
}
