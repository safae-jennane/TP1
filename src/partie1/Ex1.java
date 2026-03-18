package partie1;
import java.util.Scanner;


public class Ex1 {
	String nom;
	  int nbre;
	public static void main(String[] args) {
		Scanner  sc= new Scanner(System.in);
		  
		 System.out.println("Entre le nbre");
		  int n=sc.nextInt();
		  if(n>0){
			  System.out.println("le nbre Positif");
		  }
		  else if(n<0){
			  System.out.println("le nbre negatif");
		  }
		  else {
			  System.out.println("le nbre null"); 
		  }
	}


	
}
