import java.util.Scanner;

public class ConsumptionAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly electricity consumption (in units): ");
        double electricity = sc.nextDouble();

        System.out.print("Enter monthly water consumption (in litres): ");
        double water = sc.nextDouble();
        
        if (electricity < 100 && water < 5000) {
            System.out.println("Category: Low Consumption");
        } else if ((electricity >= 100 && electricity <= 300) && (water >= 5000 && water <= 10000)) {
            System.out.println("Category: Moderate Consumption");
        } else {
            System.out.println("Category: High Consumption");
        }
    }
}
