package withABankAccount;

public class CardAccount extends Bank {

    public CardAccount(int allManey) {
        super(allManey);
    }

    @Override
    public void takeManey() {
        System.out.println("Сколько денег хотите снять ?");
        if(scan.hasNextInt()){
            int takeManey = scan.nextInt();
            scan.nextLine();

            int commission = takeManey / 100;
            int total = takeManey + commission;

            if(allManey >= total) {
                allManey -= total;
                System.out.println("Деньги сняты!");
                System.out.println("Снято: " + takeManey + ", комиссия: " + commission);
                System.out.println("Остаток на счете: " + allManey);
            } else {
                System.out.println("Недостаточно средств! Нужно: " + total);
            }
        }
        else {
            System.out.println("Введите целое число!");
        }
    }
}