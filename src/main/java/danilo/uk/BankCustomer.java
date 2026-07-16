package danilo.uk;

import java.util.ArrayList;
import java.util.List;

public class BankCustomer {
    private final String name;
    private final int id;
    private static int LAST_ID = 1;
    private final List<BankAccount> accounts;

    public BankCustomer(String name, List<BankAccount> accounts) {
        this.name = name;
        this.accounts =  accounts == null ? null: new ArrayList<>(accounts);
        this.id = LAST_ID++;
    }

    public String getName() {
        return name;
    }

    public List<BankAccount> getAccounts() {
        return accounts == null ? null: new ArrayList<>(accounts);
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer %s\n".formatted(name));
        sb.append("Id %d".formatted(id));
        accounts.forEach(s-> sb.append(s).append(" "));
        return sb.toString();
    }
}
