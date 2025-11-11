package p3;

public class P3_Main {
	public static void main(String[] args) {
		boolean x = false;
		boolean y = false;
		
		if(!(x!=y && x==y)) {
			System.out.println("1"); 
		}
		if(x || true) {
			System.out.println("2");
		}
		if(x && false) {
			System.out.println("3");
		}
		if((x&&!y)||(!x)) {
			System.out.println("4");
		}
	}
}
