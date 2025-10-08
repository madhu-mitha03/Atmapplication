package Atmsoftware;
import java.util.Scanner;
public class Removeuser {
	Scanner sc = new Scanner(System.in);
	Adduser user;
	public Removeuser(Adduser user) {
		this.user=user;
	}
	public void removeuser() {
   	 System.out.println("Enter the account number to remove: ");
   	 String accountNumber = sc.nextLine();
   	 sc.next();
   	 boolean found = false;
   	 
   	 for(int i = 0 ;i<user.index;i++) {
   		 if(user.arr[i].getaccountNumber()==accountNumber) {
   			 user.arr[i]=user.arr[user.index-1];
   			 user.arr[user.index-1]=null;
   			 user.index--;
   			 found= true;
   			 System.out.println("Account successfully removed");
   			 break;
   		 }
   	 }if(found) {
   		 System.out.println("Account not found");
   	 }
    }

}
