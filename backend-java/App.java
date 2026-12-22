import java.util.Scanner;

public class App {
    
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);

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

        }while (attempts < 3 && !isAuthenticated) ;

        if(isAuthenticated){
            System.out.println("Welcome to your bank");
        }
        while(isAuthenticated && isSessionActive){

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            if (choice == 1){

                int deposit;
                int newBalance;

                System.out.print("Enter your deposit amount: ");
                deposit = scanner.nextInt();


                if(deposit <= 0 ){
                    System.out.println("Amount set to be deposited is invalid");
                }
                else if(deposit < 50){
                    System.out.println("Amount set to be deposited is less than required amount (Minimum required is R50)");
                }
                else{
                    System.out.println("Deposit successful");
                    newBalance = deposit + balance;
                    balance = newBalance;
                    System.out.println("Current Balance: " + currency + balance);
                }
            }
            else if(choice == 2){

                int withdraw;
                int newBalance;

                System.out.print("Enter amount to withdraw: ");
                withdraw = scanner.nextInt();

                if(withdraw <= 0 ){
                    System.out.println("Amount set to be withdrawn is invalid");
                }
                else if(withdraw < 50){
                    System.out.println("Amount set to be withdrawn is less than required amount (Minimum required is R50)");
                }
                else if(withdraw > balance){
                    System.out.println("Amount set to be withdrawn exceeds current balance");
                }
                else{
                    System.out.println("Withdrawal successful");
                    newBalance = balance - withdraw;
                    balance = newBalance;
                    System.out.println("Current Balance: " + currency + balance);
                }
            }
            else if(choice == 3){
                System.out.println("Balance: " + currency + balance);
            }
            else if(choice == 4){
                System.out.println("Thank you... Goodbye");
                isSessionActive = false;
            }
            else {
                System.out.println("Invalid choice");
            }
        }


        if (!isAuthenticated){
            System.out.println("Card is locked please contact or visit your bank");
        }

        scanner.close();

    }
}
