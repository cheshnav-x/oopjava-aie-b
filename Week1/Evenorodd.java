import java.util.*;
public class Evenorodd {
    public static void main(String[] args) {
        int num;
        
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the number: ");

        num = read.nextInt();

        if (num % 2 == 0 && num > 0)
            System.out.println("Even & Positive");
        else if (num % 2 == 0 && num == 0)
            System.out.println("Even & Zero");
        else if (num % 2 == 0 && num < 0)
            System.out.println("Even & Negative");
        else
        if (num > 0)
            System.out.println("Odd & Positive");
        else
            System.out.println("Odd & Negative");
    }
}
