package Atmsoftware;
import java.util.Scanner;

public class Adduser {
    
        Scanner sc = new Scanner(System.in);
        Accountcreation[]arr = new Accountcreation[10];
        int index = 0;
        
        public void adduser() {
        System.out.print("Enter the username: ");
        String username = sc.nextLine();

        System.out.print("Enter the location: ");
        String location = sc.nextLine();

        System.out.print("Enter the accountNumber: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter the balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter the pin: ");
        long pin = sc.nextLong();

        arr[index++] = new Accountcreation(username, location, accountNumber, pin, balance);
        System.out.println("account added succefully");

        
    }
     public void displayDetails() {
    	 for(int i =0;i<index;i++) {
    		 System.out.println("------Account Details----");
    		 System.out.println("user name:"+arr[i].getusername());
    		 System.out.println("location:"+arr[i].getlocation());
    		 System.out.println("accountNumber:"+arr[i].getaccountNumber());
    		 System.out.println("balance:"+arr[i].getbalance());
    		 System.out.println("pin:"+arr[i].getpin());
    		 System.out.println("=======================");
            }

     }
}
     
    
     
        
     
