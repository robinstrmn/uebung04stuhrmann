package h2;

public class H2_Main {

	public static void main(String[] args) {
		boolean x = false, y = false, a = true, b = false, c = false;
		int input = 10;
		if (input >= 10) {x = true;
		}
		else {
			x = false;
		}
		if (input % 10 == 1) {y = true;}
		else {y = false;}
 boolean E1 = x;
 boolean E2 = y;
 boolean E3 = (x!=y);
 if (E1&E2) {
	 a = true;
 }
 else {
	 a = false;
 }
 if (E1|E3) {
	 b = true;
 }
 else {
	 b = false;
 }
 if (E2 == false) {
	 c = true;
 }
 else {
	 c = false;
 }
 System.out.println("Input: " + input);
 System.out.println("x: " + x + ", y: " + y);
 System.out.println("E1: " + E1 + ", E2: " + E2 + ", E3: " + E3);
 System.out.println("a: " + a + ", b: " + b + ", c: " +c) ;
}
	}


