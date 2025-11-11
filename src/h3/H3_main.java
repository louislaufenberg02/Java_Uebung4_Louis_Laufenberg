package h3;

public class H3_main {
	public static void main(String[] args) {
		float celsiusFloat = 14.2F;
		float fahrenheitFloat = 1;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 1;
		
		fahrenheitFloat = celsiusFloat * (float) 9/5 + 32;
		System.out.println(fahrenheitFloat);
		
		fahrenheitDouble = celsiusDouble * (float) 9/5 + 32;
		System.out.println(fahrenheitDouble);
	}
}
