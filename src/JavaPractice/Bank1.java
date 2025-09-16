package JavaPractice;

public class Bank1 {
	static int currentBalance = 1000;
	public static void greetCustomer( ) {
		System.out.println("Hello, Welcome to the HDFC netbanking platform");
	}
	
	public void deposit (int amount) {
		currentBalance = currentBalance + amount;
		System.out.println("Amount deposited successfully");
		
	}
	
	public static void withdrawal(int amount) {
		currentBalance = currentBalance - amount;
		System.out.println("Amount withdrawan successfully");
		
	}
	
	public int getCurrentBalance () {
		return currentBalance;
		
	}
public static void main(String [] args) {
	greetCustomer();
	Bank1 bank = new Bank1();
	bank.deposit(299);
	//bank.getCurrentBalance();
	System.out.println("Current balance is " + bank.getCurrentBalance());
	withdrawal(299);
	System.out.println("Current balance is " + bank.getCurrentBalance());
	
}
}
