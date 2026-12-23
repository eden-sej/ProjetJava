public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenue dans ProjetJava !");
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue dans ProjetJava !");
        System.out.print("Quel est ton prénom ? ");
        String prenom = scanner.nextLine();
        System.out.println("Enchanté, " + prenom + " !");
        scanner.close();
    }
}
