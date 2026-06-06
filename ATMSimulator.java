import java.util.Scanner;

public class ATMSimulator {
    static double balance = 10000;

    public static double checkBalance() {
        return balance;
    }

    public static void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public static void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println("Balance: Rs." + checkBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    withdraw(sc.nextDouble());
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        sc.close();
    }
}