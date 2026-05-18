import java.util.Scanner;

public class ExpertSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Fever (yes/no): ");
        String fever = sc.nextLine();

        System.out.print("Cough (yes/no): ");
        String cough = sc.nextLine();

        System.out.print("Headache (yes/no): ");
        String headache = sc.nextLine();

        if (fever.equals("yes") && cough.equals("yes"))
            System.out.println("Possible Disease: Flu");

        else if (fever.equals("yes") && headache.equals("yes"))
            System.out.println("Possible Disease: Malaria");

        else if (cough.equals("yes"))
            System.out.println("Possible Disease: Cold");

        else
            System.out.println("No major disease detected");
    }
}