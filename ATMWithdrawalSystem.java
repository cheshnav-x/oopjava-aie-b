import java.util.Scanner;

public class ATMWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double withdrawAmount = sc.nextDouble();

        if (withdrawAmount >= 0) {
            if (withdrawAmount <= balance) {
                balance -= withdrawAmount;
                System.out.printf("Withdrawal successful! Remaining balance: %.2f\n", balance);
            } else {
                System.out.println("Error: Insufficient balance.");
            }
        } else {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
        }
    }
}
