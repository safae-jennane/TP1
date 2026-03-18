package Partie2;

import java.util.Scanner;

public class Ex5 {

		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			System.out.println("Entrer la taille du tableau");
			int n = sc.nextInt();
			int[] T =new int[n];
			for(int i=0;i<n;i++) {
				System.out.println(" entrez element  "+i+":");
				T[i]=sc.nextInt();
			}
			System.out.println("les elements du tableau");
			for(int i=0;i<n;i++) {
				System.out.println(T[i]);
			}
			sc.close();
			

		}
	}


