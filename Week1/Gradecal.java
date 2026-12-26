import java.util.*;
public class Gradecal {
    public static void main(String[] args) {
        int m1, m2, m3, m4, m5;
        
        Scanner read = new Scanner(System.in);
        System.out.println("Enter your marks in 5 subjects (out of 100 each): ");

        m1 = read.nextInt();
        m2 = read.nextInt();
        m3 = read.nextInt();
        m4 = read.nextInt();
        m5 = read.nextInt();

        int per = (m1+m2+m3+m4+m5)/(5);

        if (per>500 || per<0)
            System.out.println("Enter the correct values.");

        if (per >= 90)
            System.out.println("Grade A");
        else if (per >= 80)
            System.out.println("Grade B");
        else if (per >= 70)
            System.out.println("Grade C");
        else if (per >= 60)
            System.out.println("Grade D");
        else if (per >= 50)
            System.out.println("Grade E");
        else
            System.out.println("Grade F");
    }
}
