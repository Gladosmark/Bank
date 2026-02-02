import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount{
    private String accountNumber;
    private BigDecimal balance;
    private User owner;
    private List<Transaction> transactions;

    public BankAccount(String accountNumber,BigDecimal balance, User owner, List<Transaction> transactions){
        this.accountNumber = accountNumber;
        this.balance = BigDecimal.ZERO;
        this.owner = owner;
        this.transactions = new ArrayList<>();
    }

    public BankAccount(String accountNumber, User owner){
        this.accountNumber = accountNumber;
        this.balance = BigDecimal.ZERO;
        this.owner = owner;
        this.transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        balance =  balance.add(amount);

        AddTransactions(new Transaction("DEPOSIT", amount,this));
    }
    
    public void withdraw(BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        if(balance.compareTo(amount) <= 0){
            throw new IllegalArgumentException("Недостаточно средств");
        }

        balance.subtract(amount);
        AddTransactions(new Transaction("WITHDRAWAL", amount,this));
    }
     

    public BigDecimal getBalance(){
        return balance;
    }

    public void AddTransactions(Transaction transaction){
        transactions.add(transaction);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public String getaccountNumber(){
        return accountNumber;
    }
    public User getOwner(){
        return owner;
    }
}