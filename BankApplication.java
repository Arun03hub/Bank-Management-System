package Bank;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankApplication {
    static  Scanner sc=new Scanner(System.in);
    static  int userchoice=0;

    static  void menu(){
        System.out.println("--------BANK--------");
        System.out.println("1.Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("--------------------");
        System.out.println("Enter the choice :");
        userchoice=sc.nextInt();
    }
    //check Balance
    static  void checkBalance(BankApplicationSetUp bank){
        System.out.println("Current Balance :"+bank.getCheckBalance());
    }
    //Deposit
    static void deposit(BankApplicationSetUp bank){
        while(true){
            try{
                System.out.println("Enter the amount:");
                double amount=sc.nextDouble();
                if(amount <= 0){
                    System.out.println("Amount must be positive!");
                    continue;
                }
                bank.setCheckBalance(bank.getCheckBalance()+amount);
                System.out.println("Deposit successful");
                break;
            }catch (InputMismatchException e){
                System.out.println("Please enter only number");
                sc.nextLine();
            }
        }
    }
    //Withdraw
    static  void withdraw(BankApplicationSetUp bank){
        while(true){
            try{
                System.out.println("Enter the amount:");
                double amount=sc.nextDouble();
                if(amount>bank.getCheckBalance()){
                    System.out.println("Insufficient amount");
                }else{
                    bank.setCheckBalance(bank.getCheckBalance()-amount);
                    System.out.println("Withdraw successful");
                }
                break;
            }catch (InputMismatchException e){
                System.out.println("Please enter only number");
                sc.nextLine();
            }
        }
    }

    public  static  void main(String[] args){
        BankApplicationSetUp bank=new BankApplicationSetUp();

        try{
            while(userchoice!=4){
                menu();
                switch (userchoice){
                    case 1:checkBalance(bank);break;
                    case 2:deposit(bank);break;
                    case 3:withdraw(bank);break;
                    case 4: System.out.println("Thank You ! Visit Again");break;
                    default: System.out.println("Enter the valid choice");
                }
            }
        }finally {
            sc.close();
        }
    }
}
