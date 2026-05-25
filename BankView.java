import java.util.Scanner;

class BankView {

    Scanner sc = new Scanner(System.in);

    void showMenu() {
        System.out.println("\n--- Bank Menu ---");
        System.out.println("1. Display Accounts");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }

    int getChoice() {
        System.out.print("Enter choice: ");
        return sc.nextInt();
    }

    int getAccNo() {
        System.out.print("Enter Account Number: ");
        return sc.nextInt();
    }

    double getAmount() {
        System.out.print("Enter Amount: ");
        return sc.nextDouble();
    }

    void displayAccounts(Account[] accounts, int count) {
        System.out.println("\nAccounts:");
        for (int i = 0; i < count; i++) {
            System.out.println(accounts[i].accNo + " - " +
                    accounts[i].name + " - Balance: " +
                    accounts[i].balance);
        }
    }

    void showMessage(String msg) {
        System.out.println(msg);
    }
}