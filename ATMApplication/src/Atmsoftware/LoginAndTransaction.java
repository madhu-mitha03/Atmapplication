package Atmsoftware;
import java.util.Scanner;

public class LoginAndTransaction {
	Scanner sc = new Scanner(System.in);
	Adduser user;
	
	
	public  LoginAndTransaction(Adduser user){
		this.user=user;
	}
	 public void loginAndTransaction() {
    	 System.out.println("Enter the accountNumber: ");
    	 String accountNumber = sc.next();
    	 
    	 System.out.println("Enter the pin");
    	 long pin = sc.nextLong();
         Accountcreation freespace=null;
         boolean found=false;
         for(int i =0;i<user.index;i++) {
        	 if(user.arr[i].getaccountNumber().equals(accountNumber) && user.arr[i].getpin()==pin) {
        		 freespace=user.arr[i];
        		 found=true;
        		 break;
        		 
        	 }
         }if(found) {
         while(true) {
        	 System.out.println("----Transaction menu-----");
        	 System.out.println("1.withdraw money");
        	 System.out.println("2.deposite money");
        	 System.out.println("3.check Balance");
        	 System.out.println("4.logout");
        	 System.out.println("Enter your choice");
        	 int choice = sc.nextInt();
        	 switch(choice) {
        	 case 1:
        		 System.out.println("Enter the amount to withdraw");
        		 int withdraw=sc.nextInt();
        		 if(withdraw<100) {
        			 System.out.println("Amount mustt be positive");
        		 }else if(withdraw>freespace.getbalance()) {
        			 System.out.println("Insufficient balance");
        		 }
        		 else {
        			 freespace.setbalance(freespace.getbalance()-withdraw);
        			 System.out.println("withdraw successfull");
        		 }
        		 break;
        	 case 2:
        		 System.out.println("Enter the amount to deposite");
        		 int deposite=sc.nextInt();
        		 if(deposite<100) {
        			 System.out.println("Amount mustt be positive");
        		 }else if(deposite>freespace.getbalance()) {
        			 System.out.println("Insufficient balance");
        		 }
        		 else {
        			 freespace.setbalance(freespace.getbalance()+deposite);
        			 System.out.println("deposite successfull");
        	 }
        		 break;
        	 case 3:
        		 System.out.println("your current balance: "+freespace.getbalance());
        		 break;
        	 case 4:
        		 System.out.println("logout successfull");
        		 return;
        		 default:
        			 System.out.println("invalid options");
         }
    	 
         }
     }else {
    	 System.out.println("account not found");
     }
}

}
