package partie1;
import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("entrez un nombre :");
		int n = sc.nextInt();
		System.out.println("Table de multiplication :");
		int i;
		for(  i=1 ;  i<=10 ; i++) {
			System.out.println(n+ "*" +i+"="+(n*i));
		}
		sc.close();
	}

}
