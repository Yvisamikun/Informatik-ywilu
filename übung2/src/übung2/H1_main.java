package übung2;

public class H1_main {
	private static final int tester = 10;
	public static int Z = 10;
	
	public static void main(String[] arge) {
	
		int ergebnis = minus(Z, tester);
		
		if (ergebnis > 0) {
			System.out.println("Neues Z:" + ergebnis);
		 }
		else {
			System.out.println("Z bleibt:" + Z);
		 }
	
	}
	
	
	public static int minus(int z,int tester) {
		return Z - tester;
	


	
	}}






