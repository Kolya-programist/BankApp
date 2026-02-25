package withABankAccount;

public class Main {
    public static void main(String[] args) {
Bank chet = new Bank(1000);
        for(;;){
chet.showManey();
chet.putManey();
chet.putManey();
chet.takeManey();
chet.showManey();
chet.continOperashion();
}
    }
}
