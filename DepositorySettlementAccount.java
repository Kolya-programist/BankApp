package withABankAccount;
import java.time.*;
public class DepositorySettlementAccount extends Bank {
    private  LocalDate lastDepositDate;
    public DepositorySettlementAccount(int allManey) {
        super(allManey);
        this.lastDepositDate = LocalDate.now();
    }
    @Override
public void putManey(){
        super.putManey();
        lastDepositDate = LocalDate.now();
    System.out.println("Дата пополнения: " + lastDepositDate);
}

    @Override
    public void takeManey() {
        LocalDate current = LocalDate.now();
        if(lastDepositDate.plusMonths(1).isAfter(current)){
            System.out.println("Нельзя снять деньги! Месяц еще не прошел!");
            System.out.println("Вы пополнили счет " + lastDepositDate);
            System.out.println("Снять средства можно только " + lastDepositDate.plusMonths(1));
            return;
        }
        super.takeManey();
    }
}
