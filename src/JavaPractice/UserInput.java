package JavaPractice;

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("What is your name");
		String name = scanner.nextLine();
		System.out.printf("Hey %s, how are you? \n", name);
		String Status = scanner.nextLine();
		System.out.println(Status + ", What is your age?");
		int age = scanner.nextInt();
		//System.err.println("Thank you for the information,Please confirm that your age is " + age);
		scanner.close();
	
		Scanner scanner1 = new Scanner(System.in);
		System.out.println("What is your name?");
		String name1 = scanner1.nextLine();
		System.out.printf("Hey %s, how are you? \n", name1);
		String status = scanner1.nextLine();
		System.out.println(status + ", what is your age?");
		int ages = scanner1.nextInt();
		System.out.println("Thank you for letting your age "+ ages);
		scanner1.close();
	}

}
