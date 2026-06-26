import java.util.Random;

public class HeadsOrTails {
    public static void main(String[] args) {
        Random random = new Random();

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
    }
}