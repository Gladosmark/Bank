import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private String id;
    private String name;
    private List<BankAccount> accounts;

    public User(String name){
        this.id = UUID.randomUUID().toString(); 
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account){
        accounts.add(account);
    }

    public List<BankAccount> getAccounts(){
        return accounts;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}
