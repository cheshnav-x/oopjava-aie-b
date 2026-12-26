import java.util.*;
public class Eligibility {
    public static void main(String[] args) {
        int age;
        
        Scanner read = new Scanner(System.in);
        System.out.println("Enter your age: ");

        age = read.nextInt();

        if (age >= 60)  {
            System.out.println("Eligible to vote.");
            System.out.println("Eligible for a driving license.");
            System.out.println("Senior citizen.");
        } else if (age >= 18) {
            System.out.println("Eligible to vote.");
            System.out.println("Eligible for a driving license.");
            System.out.println("Not a senior citizen.");
        } else {
            System.out.println("Not eligible to vote.");
            System.out.println("Not eligible for a driving license.");
            System.out.println("Not a senior citizen.");
    }
}
}

