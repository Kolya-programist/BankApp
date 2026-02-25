package withABankAccount;

import java.util.Scanner;

public class Bank {
    protected Scanner scan = new Scanner(System.in);
    protected int allManey;
    public Bank(int allManey){
        this.allManey = allManey;
    }

    public void putManey(){
        System.out.println("Сколько денег хотите положить ?");
        if(scan.hasNextInt()){
            int maneyPut = scan.nextInt();
            scan.nextLine();
            allManey += maneyPut;
            System.out.println("Вы положили деньги");
        }
        else{
            System.out.println("Введите целое число!");
            continOperashion();
        }
    }

    public void takeManey(){
        System.out.println("Сколько денег хотите снять ?");
        if(scan.hasNextInt()){
            int maneyTake = scan.nextInt();
            scan.nextLine();
            if(maneyTake <= allManey) {
                allManey -= maneyTake;
                System.out.println("Вы сняли деньги");
            }
            else{
                System.out.println("У вас не хватает средств!");
            }
        }
        else{
            System.out.println("Введите целое число!");
            continOperashion();
        }
    }

    public void showManey(){
        System.out.println(allManey);
    }

    public void continOperashion(){
        System.out.println("Желаете продолжить ? \n да/нет");
        String yesOrNo = scan.nextLine();
        if (yesOrNo.equals("да")){

        }
        else if(yesOrNo.equals("нет")){
            System.out.println("Хорошо, программа завершена");
            System.exit(0);
        }
        else {
            System.out.println("Не понял вас!");
            continOperashion();
        }
    }
}
