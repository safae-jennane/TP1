package partie4;

import java.util.Scanner;

public class Ex14 {

    public static void main(String[] args) {

        System.out.println("Entrer une chaine de caractere :");

        Scanner sc = new Scanner(System.in);
        String ch = sc.nextLine();

        String inv = "";

        for(int i = ch.length()-1 ; i>=0 ; i--){
            inv += ch.charAt(i);
        }

        if(ch.equals(inv)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Non palindrome");
        }

        sc.close();
    }

}

