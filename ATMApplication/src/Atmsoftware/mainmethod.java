package Atmsoftware;

import java.util.Scanner;

public class mainmethod {
	 public static void main(String[] args) {
    	 Scanner sc = new Scanner(System.in);
    	 Adduser ref = new Adduser();
    	 Removeuser r = new Removeuser(ref);
    	 LoginAndTransaction l= new LoginAndTransaction(ref);
    	 Adminlogin ad=new Adminlogin();
    	 boolean found=true;
    	 
    	 while(true) {
    		 System.out.println("1.Add user\n"+"2.Display Details(Admin only)\n"+"3.Remove user(Admin only)\n"+"4.Login and Transaction\n"
    	 +"5.Admin login\n"+"6.Exit");
    		 System.out.println("Enter the choice: ");
    		 int choice= sc.nextInt();
    		 switch(choice) {
    		 case 1:ref.adduser();
    		         break;
    		 case 2:
    			 ref.displayDetails();
    			 break;
    		 case 3: r.removeuser();
    		         break;
    		 case 4: l.loginAndTransaction();
    		          break;
    		 case 5: ad.adminlogin();
    		          break;
    		 case 6: 
    			 System.out.println("Exiting.. Thank you!");
    			 return;
    		default :
    			System.out.println("Enter vaild choice");
    		 }
    	 }
    	 
     }
}	