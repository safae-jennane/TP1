package partie4;
import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
    	System.out.println("Entre une chaine de caractére : " );
        Scanner sc = new Scanner(System.in);
        String ch = sc.nextLine();  
        
        int count = 0;
        
        for(int i=0; i<ch.length(); i++){
            char c = ch.charAt(i);

            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||
               c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
                count++;
            }
        }
        sc.close();
        System.out.println("Nombre de voyelles = " + count);
    }
   
}
