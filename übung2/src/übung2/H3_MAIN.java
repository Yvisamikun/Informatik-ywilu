package übung2;

public class H3_MAIN {

	public static void main(String[] args) {
		int i = 900; int j = 99;  int k = -10;
		boolean Ausdruck1 = false;
		boolean Ausdruck2 = false;
		boolean Ausdruck3 = false;

	 if(i>j&&i>200&&j>100) {
		 Ausdruck1 = true;
		 Ausdruck2 = true;
		 Ausdruck3 = true;
		 k=3;
	 }
	 if(i<j&&i<200&&j<100) {
		 
		 k=4;
	 }
	  if(i>j&&i<200&&j<100) {
		 Ausdruck1 = true;
		 Ausdruck2 = false;
		 Ausdruck3 = false;
		 k=1;
	 }
	  if(i>j&&i>200&&j<100) {
		 Ausdruck1 = true;
		 Ausdruck2 = true;
		 Ausdruck3 = false;
		 k=2;
	 }
	 else {
		 if(i>j) {
			Ausdruck1 = true; 	 			 
		 }
		 else if (i>200) {
			Ausdruck2 = true;
		 }
		 else if(j>100) {
			Ausdruck3 = true;
		 }
		 
	 }
	 System.out.println("Ausdruck1" + Ausdruck1);
	 System.out.println("Ausdruck2" + Ausdruck2);
	 System.out.println("Ausdruck3" + Ausdruck3);	 
	 System.out.println("k:" + k);
	
	}

}
