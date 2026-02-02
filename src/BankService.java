import java.math.BigDecimal;
import java.util.List;

public class BankService {
    
    public BankAccount createAccount(User user, String accountNumber) {
        

        BankAccount account = new BankAccount(accountNumber, user);
        user.addAccount(account);
        return account;
    }

    public void transfer(BankAccount source, BankAccount target, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма перевода должна быть положительной");
        }  
        if (source.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Недостаточно средств для перевода");
        }

       
        source.withdraw(amount);    
        target.deposit(amount);     
    }

    public List<Transaction> getTransactionHistory(BankAccount account) {
        return account.getTransactions();
    }

    public BigDecimal getTotalBalance(User user) {

        BigDecimal total = BigDecimal.ZERO;
        for (BankAccount account : user.getAccounts()) {
            total = total.add(account.getBalance());
        }
        return total;
    }
}
