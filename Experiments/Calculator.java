import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    public int n1, n2;

    public Calculator() {
        this.n1 = 0;
        this.n2 = 0;
    }

    public Calculator(int x, int y) {
        this.n1 = x;
        this.n2 = y;
    }

    public long addNums(int x, int y) {
        return (long) x + y;
    }

    public long subNums(int x, int y) {
        return (long) x - y;
    }

    public long prodNums(int x, int y) {
        return (long) x * y;
    }

    public double divNums(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) x / y;
    }

    public long modNums(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Modulus by zero is not allowed");
        }
        return x % y;
    }

    public void enterNums(int x, int y) {
        this.n1 = x;
        this.n2 = y;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Calculator user = new Calculator();

        /* ---- SAFE INPUT FOR NUMBERS ---- */
        try {
            System.out.println("Welcome to calculator\nEnter your numbers:");
            int x = scan.nextInt();
            int y = scan.nextInt();
            user.enterNums(x, y);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Integers expected.");
            scan.close();
            return;
        }

        boolean exit = false;

        while (!exit) {

            String menu = "Calculator Menu \n" +
                          "1. Add\n" +
                          "2. Subtract\n" +
                          "3. Multiply\n" +
                          "4. Divide\n" +
                          "5. Modulus\n" +
                          "6. Exit\n" +
                          "Enter your choice: ";

            System.out.print(menu);

            try {
                int choice = scan.nextInt();

                switch (choice) {

                    case 1 ->
                        System.out.println("Sum: " +
                                user.addNums(user.n1, user.n2));

                    case 2 ->
                        System.out.println("Diff: " +
                                user.subNums(user.n1, user.n2));

                    case 3 ->
                        System.out.println("Product: " +
                                user.prodNums(user.n1, user.n2));

                    case 4 -> {
                        try {
                            System.out.println("Quotient: " +
                                    user.divNums(user.n1, user.n2));
                        } catch (ArithmeticException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    case 5 -> {
                        try {
                            System.out.println("Remainder: " +
                                    user.modNums(user.n1, user.n2));
                        } catch (ArithmeticException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    case 6 -> {
                        System.out.println("Thank you for using Calculator!");
                        exit = true;
                    }

                    default ->
                        System.out.println("Invalid choice. Try again!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                scan.nextLine(); // clear buffer
            }
        }

        scan.close();
    }
}
