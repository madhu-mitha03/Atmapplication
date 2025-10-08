package Atmsoftware;

	public class Accountcreation {
		private String username;
		private String location;
		private String accountNumber;
		private long pin;
		private double balance;
		
		public Accountcreation(String username,String location,String accountNumber, long pin, double balance) {
			this.username=username;
			this.location=location;
			this.accountNumber=accountNumber;
			this.pin=pin;
			this.balance=balance;
			
		}
		 public String getusername() {
		        return username;
	}
		 public String getlocation() {
			 return location;
		 }
		 public String getaccountNumber() {
			 return accountNumber;
		 }
		 public long getpin() {
			 return pin;
		 }
		 public double getbalance() {
			 return balance;
		 }
		 public void setusername(String username) {
		        this.username = username;	 
	}
		 public void setlocation(String location) {
		        this.location = location;
	}
		 public void setaccountNumber(String accountNumber) {
			 this.accountNumber=accountNumber;
		 }
		 public void setpin(long pin) {
			 this.pin=pin;
		 }
		 public void setbalance(double balance) {
			 this.balance=balance;
		 }
	}

