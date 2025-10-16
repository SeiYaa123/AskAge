import java.util.InputMismatchException;
import java.util.Scanner;

public class askAge {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("=== Vérification de l'âge ===");

       int age= demanderAge(sc);

       afficherCategorie(age);

       sc.close();

    }

    public static int demanderAge (Scanner sc) {
        int age = -1;
        boolean saisieValide = false;

        while (!saisieValide) {
            System.out.println("Entrez votre âge : ");

            try {
                age=sc.nextInt();
                if(age<0){
                    System.out.println("L'âge ne peut pas etre negatif. Reesayez");
                } else {
                    saisieValide = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entree invalide : veuillez entre un chiffre.");
                sc.nextLine();
            }
            
        }
        return age;
    }

    public static void afficherCategorie(int age){
        if(age < 12 ){
            System.out.println("Enfant");
        } else if (age<18) {
            System.out.println("Adoloscent");
        } else if (age<60) {
            System.out.println("Adulte");
        } else {
            System.out.println("Senior");
        }
    }
}