package danilo.uk;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankCustomer danilo = new BankCustomer("Danilo",
                List.of(
                        new BankAccount(BankAccount.Type.ISA, 1000),
                        new BankAccount(BankAccount.Type.CHECKING,100 )));

        BankCustomer olga = new BankCustomer("Olga",
                List.of(
                        new BankAccount(BankAccount.Type.SAVINGS, 999),
                        new BankAccount(BankAccount.Type.CHECKING, 101)));

        System.out.println(danilo);
        System.out.println(olga);
        List<BankAccount> daniloList = danilo.getAccounts();
        daniloList.set(0, new BankAccount(BankAccount.Type.SAVINGS, 55));
        System.out.println(danilo);
    }
}