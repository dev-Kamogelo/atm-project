import java.util.Scanner;

public class App {
    
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);

        int balance = 1000;
        int deposit;
        int newBalance;

        char currency = 'R';

        System.out.println("Welcome to your bank");

        System.out.print("Enter your deposit amount: ");
        deposit = scanner.nextInt();

        scanner.close();

        if(deposit <= 0 ){
            System.out.println("Amount set to be deposited is invalid");
            return;
        }
        else if(deposit < 50){
            System.out.println("Amount set to be deposited is less than required amount (Minimum required is R50)");
            return;
        }
        else{
            System.out.println("Deposit successful");
            newBalance = deposit + balance;
            balance = newBalance;
            System.out.println("Current Balance: " + currency + balance);
        }

    }
}
