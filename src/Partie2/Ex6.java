package Partie2;
import java.util.Scanner;
public class Ex6 {

	public static void main(String[] args) {
		Scanner sc= new Scanner (System.in);
		int[] T = new int[10];
		for(int i =0; i<10; i++) {
			System.out.print("Entrez element"+i+":");
			T[i]=sc.nextInt();
		}
		System.out.println("Entrez le nombre a recherche" );
	    int A=sc.nextInt();
	    for(int i=0;i<10;i++) {
	    	if(T[i]==A) {
	    		System.out.println("Nombre de la position "+i);
	    	}
	    }
	    sc.close();
	}

}
