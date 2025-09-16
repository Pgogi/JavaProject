package JavaPractice;

public class Object {
	public Object() {
		
	}
	public Object (int a) {
		
	}
	
	public static void main(String[] args) {
		Object t1 = new Object();
		Object t2 = new Object(10);
		Object t3 = new Object(20);
		System.out.println(t1.hashCode());
		System.out.println(t2.hashCode());
		System.out.println(t3.hashCode());
	}

}
