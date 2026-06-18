import java.util.Scanner;
import java.util.ArrayList;
public class Bank{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        double balance = 0;
        int choice;
        boolean exitFlag =false;
        ArrayList<String> ledger = new ArrayList<>();
        while(!exitFlag){
            System.out.println("----Bank Account----");
            System.out.println("1.Deposit");
            System.out.println("2.withdraw");
            System.out.println("3.check balance");
            System.out.println("4.Ledger");
            System.out.println("5.exit");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter the deposit Ammount");
                    double deposit = sc.nextDouble();
                    balance +=deposit;
                    ledger.add("Amount deposited "+deposit);
                    System.out.println("Ammount Deposited");
                    break;
                case 2:
                    System.out.println("Enter withdraw ammount: ");
                    double withdraw = sc.nextDouble();
                    boolean insufficientFlag = false;
                    boolean lowbalnceFlag = false;
                    if(withdraw>balance){
                        insufficientFlag = true;
                        
                    }
                    else{
                        balance-=withdraw;
                        ledger.add("Withdraw Ammount :"+withdraw);
                        if(balance<=500){
                            lowbalnceFlag = true;
                        }
                    }
                    if(insufficientFlag){
                        System.out.println("Withdraw denied");
                        System.out.println("Insufficient Balance");
                    }
                    if(lowbalnceFlag){
                        System.out.println("Warning : Low Balance");
                    }
                    break;
                case 3:
                    System.out.println("Balance :"+balance);
                    break;
                case 4:
                    if(ledger.isEmpty()){
                        System.out.println("No Transactions yet");
                    }
                    else{
                        for(String transaction:ledger){
                            System.out.println(transaction);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Thank u for visiting our Bank");
                    exitFlag = true;
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
        sc.close();
        
    }
}