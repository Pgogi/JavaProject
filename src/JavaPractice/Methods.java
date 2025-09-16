package JavaPractice;

public class Methods {

	public static void fulltrottle() {
		
		System.out.println("The car is goin to fast as it can");
	}
	
	public void speed(int mxspeed) {
		
		System.out.println("Max speed of the car is : " + mxspeed);
	}
	
	public static void main(String[] args) {
		Methods.fulltrottle();
		Methods obj = new Methods();
		obj.speed(300);
		
	}

}
