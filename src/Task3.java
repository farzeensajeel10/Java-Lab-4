import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\nMENU:");
            System.out.println("A - Binary to Decimal");
            System.out.println("B - Decimal to Binary");
            System.out.println("W - Exit");

            choice = sc.next().toUpperCase().charAt(0);

            switch (choice) {

                case 'A':
                    System.out.print("Enter binary number: ");
                    String bin = sc.next();
                    int dec = Integer.parseInt(bin, 2);
                    System.out.println("Decimal: " + dec);
                    break;

                case 'B':
                    System.out.print("Enter decimal number: ");
                    int num = sc.nextInt();
                    String binary = Integer.toBinaryString(num);
                    System.out.println("Binary: " + binary);
                    break;

                case 'W':
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (choice != 'W');
    }
}