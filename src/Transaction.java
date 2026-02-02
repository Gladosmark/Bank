import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {
    private String id;
    private BigDecimal amount;
    private String type;
    private LocalDateTime date;
    private BankAccount sourceAccount;
    private BankAccount targetAccount;

    public Transaction(String type, BigDecimal amount, BankAccount sourceAccount){
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.type = type;
        this.date = LocalDateTime.now();
        this.sourceAccount = sourceAccount;
    }

    public Transaction( BigDecimal amount, BankAccount sourceAccount,BankAccount targetAccount){
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.type = "TRANSFER";
        this.date = LocalDateTime.now();
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
    }

    public String getId(){
        return id;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public String getType(){
        return type;
    }

    public LocalDateTime getDate(){
        return date;
    }
    public BankAccount getSourceAccount(){
        return sourceAccount;
    }

    public BankAccount getTargetAccount(){
        return targetAccount;
    }
}
