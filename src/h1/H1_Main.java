package h1;

public class H1_Main {

	public static void main(String[] args) {
		
		int zone = 3;
		double price = 4;
		switch (zone){
		case 1:
		price = 2;
		case 2:
		price = 2.35;
		case 3:
		case 4:
		price = 2.85;
		case 5:
		price = 3.35;
		default: 
		price = 4;
		}
		System.out.println(" " + price + " ");
		}

}
