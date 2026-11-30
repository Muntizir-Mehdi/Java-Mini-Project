import java.util.Scanner;

public class MiniProject {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to My Mini Project");
        System.out.println("1. Pattern");
        System.out.println("2. Trolly Load Calculator");
        System.out.println("3. City Name by Letter");
        System.out.println("4. Table");
        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            pattern();
        } else if (choice == 2) {
            trollyLoad();
        } else if (choice == 3) {
            cityName();
        } else if (choice == 4) {
            table();
        } else {
            System.out.println("Invalid Choice!");
        }
    }

    // 1. Pattern Program
    static void pattern() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 2. Trolly Load Program
    static void trollyLoad() {
        System.out.print("Enter total load (in maunds): ");
        int load = sc.nextInt();
        System.out.print("Enter rate per maund: ");
        int rate = sc.nextInt();

        int totalAmount = load * rate;
        int driver = 500;
        int tax = 200;
        int diesel = 1000;
        int expenses = driver + tax + diesel;
        int profit = totalAmount - expenses;

        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Total Expenses (Driver+Tax+Diesel): " + expenses);
        System.out.println("Your Profit: " + profit);
    }

    // 3. City Name Program using Switch
    static void cityName() {
        System.out.print("Enter a letter (H/K/S/L): ");
        char ch = sc.next().charAt(0);
        switch (ch) {
            case 'H':
                System.out.println("Hyderabad");
                break;
            case 'K':
                System.out.println("Karachi");
                break;
            case 'S':
                System.out.println("Sukkur");
                break;
            case 'L':
                System.out.println("Larkana");
                break;
            default:
                System.out.println("Invalid Letter!");
        }
    }

    // 4. Table Program
    static void table() {
        System.out.print("Enter number for table: ");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
