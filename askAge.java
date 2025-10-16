import java.util.Scanner;

public class askAge {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("Quel âge as-tu ?");
       int age =sc.nextInt();

       if(age<18) {
        System.out.println("Tu es mineur !");
       } else {
        System.out.println("tu es majeur !");
       }
        
       sc.close();

    }
}