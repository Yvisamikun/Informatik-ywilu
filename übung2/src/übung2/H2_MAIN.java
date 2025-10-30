package übung2;

public class H2_MAIN {

	public static void main(String[] args) {
	int i = 63;int j = 7;int k = 81;int min = 0;int max = 0 ;
		if(i<j && i<k) {
			 min = i;	
		}
		if(j<i && j<k) {
			 min = j;	
		}
		if(k<j && k<i) {
			min = k;
		}
		if(i>j && i>k) {
			 max = i;	
		}
		if(j>i && j>k) {
			 max = j;	
		}
		if(k>j && k>i) {
			 max = k;
		}
	System.out.println("Das Minimum:" + min);
	System.out.println("Das Maximum:" + max);
	
	}
	

}
