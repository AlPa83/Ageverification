import java.util.Scanner;

public class Ageverification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What is your name?");
        String nom = input.nextLine();
        System.out.println("How old are you?");
        int age = input.nextInt();
        if (age < 18 || age > 120) {
            System.out.println(nom + ", your age is wrong, go away!");
        } else {
            System.out.println(nom + ", welcome! You can enter.");
        }
    }
}