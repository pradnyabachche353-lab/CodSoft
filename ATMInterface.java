import java.util.Scanner;

class ATM {

    double balance = 5000;
    int transactions = 0;

    void checkBalance() {
        System.out.println("\nCurrent Balance: Rs." + balance);
    }

    void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("\nInvalid deposit amount!");
        }

        else {
            balance += amount;
            transactions++;

            System.out.println("\nDeposit Successful!");
            System.out.println("Amount Deposited : Rs." + amount);
            System.out.println("Current Balance  : Rs." + balance);
        }
    }

    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("\nInvalid withdrawal amount!");
        }

        else if (amount > balance) {
            System.out.println("\nInsufficient Balance!");
        }

        else {
            balance -= amount;
            transactions++;

            System.out.println("\nPlease collect your cash.");
            System.out.println("Withdrawal Successful!");
            System.out.println("Amount Withdrawn : Rs." + amount);
            System.out.println("Current Balance  : Rs." + balance);
        }
    }

    void showTransactions() {
        System.out.println("\nTotal Transactions : " + transactions);
    }
}

public class ATMInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();

        int choice;

        System.out.println("====================================");
        System.out.println("          WELCOME TO ATM");
        System.out.println("====================================");

        do {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction Count");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("\nEnter amount to deposit: Rs.");
                    double depositAmount = sc.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("\nEnter amount to withdraw: Rs.");
                    double withdrawAmount = sc.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    atm.showTransactions();
                    break;

                case 5:
                    System.out.println("\n====================================");
                    System.out.println("Final Balance      : Rs." + atm.balance);
                    System.out.println("Transactions Made  : " + atm.transactions);
                    System.out.println("Thank you for using our ATM!");
                    System.out.println("====================================");
                    break;

                default:
                    System.out.println("\nInvalid Choice! Please try again.");
            }

        } while(choice != 5);

        sc.close();
    }
}