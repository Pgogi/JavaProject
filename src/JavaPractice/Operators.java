package JavaPractice;

public class Operators {

	public static void main(String[] args) {

		//Airthmatic operator
		//int a = 96;
		//int b = 7;

		//	System.out.println(a+b);
		//System.out.println(a-b);
		//System.out.println(a*b);
		//System.out.println(a/b);
		//System.out.println(a%b);//reminder

		//Unary operator

		//System.out.println(a); //99
		//System.out.println(++a); //100
		//System.out.println(a++); //100
		//System.out.println(a); //101

		//System.out.println(a); //99
		//System.out.println(--a); //98
		//System.out.println(a--); //98
		//System.out.println(a); //97

		//Relational operator
		//System.out.println(a==b); //false
		//System.out.println(a!=b); //true
		//System.out.println(a<b);
		//System.out.println(a>b);
		//System.out.println(a<=b);
		//System.out.println(a>=b);
		
		//Conditional operator
		/* && true-true=true. true-false=false, false-false=false, false-true=false
		 */
		//System.out.println(a<b || a==b);
		
		//Assignment operator
		//a = b;
		//a += 5;
		//a -= 6;
		//a *= 2;
		//a /= 8;
		//a %= 5;
		
		int a = 6;
		int c = a++ + ++a +a-- - --a;//7+7+5-5=14
		System.out.println(c);
	}
}
