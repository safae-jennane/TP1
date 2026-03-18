package Partie2;

import java.util.Scanner;

public class EX7 {

	public static void main(String[] args) {
		Scanner sc= new Scanner (System.in);
		System.out.println("Entrer la taille du tableau");
		int n = sc.nextInt();
		int[] T =new int[n];
		for(int i=0;i<n;i++) {
			System.out.println(" entrez element  "+i+":");
			T[i]=sc.nextInt();
		}
		int max=T[0];
		 for(int i=1;i<n;i++) {
		    	if(T[i]>max) {
		    		max = T[i];
		    		
		    	}
		    	
		    }
		 System.out.println("Nombre plus grand et "+ max);
		 sc.close();
	}
	
}
