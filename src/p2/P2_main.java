package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 3, b = 5, c = 6;
		int intResult;
		double intResultCheck;
		
		double x = 1.5, y = 2.3;
		double doubleResult;
		double doubleResultCheck;
		
		intResult = c - a * 3;
		System.out.println(intResult);
		intResultCheck = (double) c - (double) a * 3;
		System.out.println("Check:" + intResultCheck);
		
		intResult = c / b;
		System.out.println(intResult);
		intResultCheck = (double) c / (double) b;
		System.out.println("Check:" + intResultCheck);
		
		intResult = a + b / c;
		System.out.println(intResult);
		intResultCheck = (double) a + (double) b / (double) c;
		System.out.println("Check: " + intResultCheck);
		
		doubleResult = (double) c / b;
		System.out.println(doubleResult);
		doubleResultCheck = (double) c / (double) b;
		System.out.println("Check:" + doubleResultCheck);
		
		doubleResult = c + (double) a / b;
		System.out.println(doubleResult);
		doubleResultCheck = (double) c + (double) a / (double) b;
		System.out.println("Check:" + doubleResultCheck);
		
		doubleResult = x + y * b;
		System.out.println(doubleResult);
		doubleResultCheck = x + y * (double) b;
		System.out.println("Check:" + doubleResultCheck); 
	}
}
