

import service.BankService;

public class ans {

    public static void main(String[] args) {

        BankService bank = new BankService();

        bank.deposit(1, 5000);

        bank.withdraw(1, 2000);

        bank.transfer(1, 2, 1000);

        bank.withdraw(1, 99999);
    }
}