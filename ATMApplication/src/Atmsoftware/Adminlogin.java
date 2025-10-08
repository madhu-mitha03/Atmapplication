package Atmsoftware;
import java.util.Scanner;
public class Adminlogin {
	Scanner sc = new Scanner(System.in);
	boolean isAdminLogged= false;
    public void adminlogin() {
   	 String adminuser = "admin";
   	 System.out.println("Admin username: ");
   	 String user = sc.next();
   	 String adminpass ="admin123";
   	 System.out.println("Admin password: ");
   	 String password = sc.next();
   	 if(adminuser.equals(user)&& adminpass.equals(password)) {
   		 isAdminLogged=true;
   		 System.out.println("Admin logged in successfully");
   	 }else {
   		 System.out.println("incorrect username or password");
   	 }
   	 }
}
