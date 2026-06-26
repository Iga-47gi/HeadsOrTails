import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Who are you?");
        System.out.print("> ");
        String name = scanner.nextLine();

        System.out.println("Hello, " + name + "!");
        System.out.println("Tossing a coin...");

        int heads = 0;
        int tails = 0;

        for (int i = 1; i <= 3; i++) {
            boolean isHeads = random.nextBoolean();

            if (isHeads) {
                System.out.println("Round " + i + ": Heads");
                heads++;
            } else {
                System.out.println("Round " + i + ": Tails");
                tails++;
            }
        }
        System.out.println("Heads: " + heads + ", Tails: " + tails);

        if (heads > tails) {
            System.out.println("You won!");
        } else {
            System.out.println("You lost!");
        }
        scanner.close();
    }
}