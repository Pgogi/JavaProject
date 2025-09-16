package JavaPractice;

public class Bank {

	static int currentBalance = 1000;
	public static void greetCustomer() {
		System.out.println("Hello, Welcome to the banking platform");
	}

	public void deposit(int amount) {
		currentBalance = currentBalance + amount;
		System.out.println("Amount deposited in account");
	}

	public static void withdrawal(int amount) {
		currentBalance = currentBalance - amount;
		System.out.println("Amount is withdrawn from account");
	}

	public int getCurrentBalance() {
		return currentBalance;

	}

	public static void main(String [] args) {
		greetCustomer();
		Bank bank = new Bank();
		bank.deposit(400);
		//bank.getCurrentBalance();
		System.out.println("Current balance is : " +bank.getCurrentBalance());
		withdrawal(299);
		System.out.println("Current balance is : " +bank.getCurrentBalance());
	}
}

