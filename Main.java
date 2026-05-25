public class Main {
    public static void main(String[] args) {

        BankController controller = new BankController(10);
        BankView view = new BankView();

        controller.addAccount(101, "Aravinth", 5000);
        controller.addAccount(102, "Kumar", 3000);

        while (true) {

            view.showMenu();
            int choice = view.getChoice();

            switch (choice) {

                case 1:
                    view.displayAccounts(controller.getAccounts(), controller.getCount());
                    break;

                case 2:
                    int accNo1 = view.getAccNo();
                    double amt1 = view.getAmount();
                    view.showMessage(controller.deposit(accNo1, amt1));
                    break;

                case 3:
                    int accNo2 = view.getAccNo();
                    double amt2 = view.getAmount();
                    view.showMessage(controller.withdraw(accNo2, amt2));
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}