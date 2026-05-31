import java.util.Scanner;

public class index {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.next());

            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.next());

            int result = a / b;

            System.out.println("Result = " + result);
        }

        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        catch (NumberFormatException e) {
            System.out.println("Error: Invalid number entered.");
        }

        catch (Exception e) {
            System.out.println("Some other exception occurred.");
        }

        sc.close();
    }
}