public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenue dans ProjetJava !");
    }
}
import java.util.Scanner;
// Classe principale du programme ProjetJava
public class Main {
    // Point d'entrée du programme
    public static void main(String[] args) {
        // Création d'un objet Scanner pour lire les saisies au clavier
        Scanner scanner = new Scanner(System.in);
        // Affichage du message de bienvenue
        System.out.println("Bienvenue dans ProjetJava !");
        // Demande du prénom à l'utilisateur
        System.out.print("Quel est ton prénom ? ");
        String prenom = scanner.nextLine();
        // Affichage du message personnalisé avec le prénom saisi
        System.out.println("Enchanté, " + prenom + " !");
        // Fermeture du Scanner pour libérer les ressources
        scanner.close();
    }
}
