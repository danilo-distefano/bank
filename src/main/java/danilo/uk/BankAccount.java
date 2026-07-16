package danilo.uk;

public class BankAccount {
    public enum Type {
        CHECKING, SAVINGS, ISA
    }
    private double balance;
    private final Type type;

    public BankAccount(Type type, double balance) {
        this.type = type;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public Type getType() {
        return type;
    }

    public void addMoney(double amount){
        this.balance+=amount;
    }

    public void withdrawMoney(double amount){
        if (balance >= amount) {
            this.balance-=amount;
            System.out.printf("Successfully withdrawn %s", amount);
        } else {
            System.out.println("Not enough money");
        }
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "balance=" + balance +
                ", type=" + type +
                '}';
    }
}
