package partie3;

import java.util.Scanner;


public class Ex10 {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
  
  int[][] m = new int[3][3];
  int[][] t = new int[3][3];

  System.out.println("Entrer les elements de la matrice :");

  // remplissage de la matrice
  

  for(int i=0;i<3;i++){
      for(int j=0;j<3;j++){
          m[i][j] = sc.nextInt();
      }
  }

  // calcul de la transposee
  
  for(int i=0;i<3;i++){
      for(int j=0;j<3;j++){
          t[i][j] = m[j][i];
      }
  }

  System.out.println("Transposee :");

  for(int i=0;i<3;i++){
      for(int j=0;j<3;j++){
          System.out.print(t[i][j] + " ");
      }
      System.out.println();
  }

 }

}