class BankController {

    Account[] accounts;
    int count;

    BankController(int size) {
        accounts = new Account[size];
        count = 0;
    }

    void addAccount(int accNo, String name, double balance) {
        accounts[count++] = new Account(accNo, name, balance);
    }

    Account findAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accNo == accNo) {
                return accounts[i];
            }
        }
        return null;
    }

    String deposit(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc == null) return "Account Not Found";

        acc.balance += amount;
        return "Deposit Successful";
    }

    String withdraw(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc == null) return "Account Not Found";

        if (acc.balance >= amount) {
            acc.balance -= amount;
            return "Withdrawal Successful";
        }
        return "Insufficient Balance";
    }

    Account[] getAccounts() {
        return accounts;
    }

    int getCount() {
        return count;
    }
}