import java.util.Scanner;

public class App {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        

        int correctPin = 1234;
        int balance = 1000;
        char currency = 'R';
        int enteredPin;
        int attempts = 0;
        boolean isAuthenticated = false;
        boolean isSessionActive = false;

        do {
            System.out.print("Enter PIN: ");
            enteredPin = scanner.nextInt();
            attempts++;

            if(enteredPin == correctPin){
                isAuthenticated = true;
                isSessionActive = true;
            }
            else {
                System.out.println("Incorrect PIN. Attempts Left: " + (3 - attempts));
            }

        } while (attempts < 3 && !isAuthenticated) ;

        if(isAuthenticated){
            System.out.println("Welcome to your bank");
        }

        while(isAuthenticated && isSessionActive) {

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> balance += deposit();
                case 2 -> balance -= withdraw(balance);
                case 3 -> checkBalance(currency, balance);
                case 4 -> {
                        isSessionActive = false;
                        System.out.println("Thank you... Goodbye");
                        }
                default -> System.out.println("Invalid choice");
            }
        }

        if (!isAuthenticated){
            System.out.println("Card is locked please contact or visit your bank");
        }
        scanner.close();
    }

    static int deposit(){
        int amount;

        System.out.print("Enter your deposit amount: ");
        amount = scanner.nextInt();

        if(amount <= 0 ){
            System.out.println("Amount set to be deposited is invalid");
            return 0;
        }
        else if(amount < 50){
            System.out.println("Amount set to be deposited is less than required amount (Minimum required is R50)");
            return 0;
        }
        else{
            System.out.println("Deposit successful");
            return amount;
        }
    }
    static int withdraw(int balance) {

        int amount;

        System.out.print("Enter amount to withdraw: ");
        amount = scanner.nextInt();

        if(amount <= 0 ){
            System.out.println("Amount set to be withdrawn is invalid");
            return 0;
        }
        else if(amount < 50){
            System.out.println("Amount set to be withdrawn is less than required amount (Minimum required is R50)");
            return 0;
        }
        else if(amount > balance){
            System.out.println("Amount set to be withdrawn exceeds current balance");
            return 0;
        }
        else{
            System.out.println("Withdrawal successful");
            return amount;
        }
    }
    static void checkBalance(char currency, int balance){
        System.out.println("Balance: " + currency + balance);
    }
}
