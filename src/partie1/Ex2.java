package partie1;
import java.util.Scanner;


public class Ex2 {
	String nom;
	  int nbre;
	public static void main(String[] args) {
		Scanner  sc= new Scanner(System.in);
		  int max=0;
		 System.out.println("Entre les  nbre 1");
		  int n1=sc.nextInt();
		  System.out.println("Entre le  nbre 2");
		  int n2=sc.nextInt();
		  System.out.println("Entre le  nbre 3");
		  int n3=sc.nextInt();

		  if(n1>=max) {
				max=n1;
				
			}
			if(n2>=max){
				max=n2;
				
			}
			if(n3>=max){
				max=n3;
				
			}
		  System.out.println("le maxe "+max);

			}
	



}
