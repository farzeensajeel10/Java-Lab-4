import java.util.Scanner;

public class Task3 {

    // Convert ANY base to decimal
    public static int toDecimal(String number, int base) {
        return Integer.parseInt(number, base);
    }

    // Convert decimal to ANY base
    public static String fromDecimal(int number, int base) {
        return Integer.toString(number, base);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\nMENU:");
            System.out.println("A - Convert TO decimal");
            System.out.println("B - Convert FROM decimal");
            System.out.println("C - Addition");
            System.out.println("D - Subtraction");
            System.out.println("E - Multiplication");
            System.out.println("F - Division");
            System.out.println("W - Exit");

            choice = sc.next().toUpperCase().charAt(0);

            switch (choice) {

                case 'A': {
                    System.out.print("Enter number: ");
                    String num = sc.next();

                    System.out.print("Enter base (2,3,4,5,6,8,9,10,16): ");
                    int base = sc.nextInt();

                    int result = toDecimal(num, base);
                    System.out.println("Decimal result: " + result);
                    break;
                }

                case 'B': {
                    System.out.print("Enter decimal number: ");
                    int num = sc.nextInt();

                    System.out.print("Enter target base: ");
                    int base = sc.nextInt();

                    String result = fromDecimal(num, base);
                    System.out.println("Converted: " + result);
                    break;
                }

                case 'C':
                case 'D':
                case 'E':
                case 'F': {

                    System.out.print("Enter first number: ");
                    String num1 = sc.next();
                    System.out.print("Enter base of first number: ");
                    int base1 = sc.nextInt();

                    System.out.print("Enter second number: ");
                    String num2 = sc.next();
                    System.out.print("Enter base of second number: ");
                    int base2 = sc.nextInt();

                    int dec1 = toDecimal(num1, base1);
                    int dec2 = toDecimal(num2, base2);

                    int result = 0;

                    switch (choice) {
                        case 'C':
                            result = dec1 + dec2;
                            break;
                        case 'D':
                            result = dec1 - dec2;
                            break;
                        case 'E':
                            result = dec1 * dec2;
                            break;
                        case 'F':
                            if (dec2 != 0) {
                                result = dec1 / dec2;
                            } else {
                                System.out.println("Cannot divide by zero!");
                                continue;
                            }
                            break;
                    }

                    System.out.print("Enter result base: ");
                    int resultBase = sc.nextInt();

                    String finalResult = fromDecimal(result, resultBase);
                    System.out.println("Result: " + finalResult);

                    break;
                }

                case 'W':
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 'W');
    }
}