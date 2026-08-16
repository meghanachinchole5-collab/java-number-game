import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class DecodeLabs_Java_P1 {

    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 7; // attempt limiter

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        int roundsPlayed = 0;
        boolean playAgain = true;

        System.out.println("=========================================");
        System.out.println(" Welcome to the DecodeLabs Number Game!");
        System.out.println(" Guess the number between " + MIN_RANGE + " and " + MAX_RANGE);
        System.out.println(" You have " + MAX_ATTEMPTS + " attempts per round.");
        System.out.println("=========================================");

        // do-while loop for session persistence (Play again? Y/N)
        do {
            roundsPlayed++;
            boolean won = playRound(sc, random);
            if (won) {
                score++;
            }

            System.out.print("\nPlay again? (Y/N): ");
            String choice = sc.next();
            sc.nextLine(); // flush buffer
            playAgain = choice.equalsIgnoreCase("Y");

        } while (playAgain);

        System.out.println("\n=========================================");
        System.out.println(" Game Over! Rounds played: " + roundsPlayed);
        System.out.println(" Final Score: " + score + " / " + roundsPlayed);
        System.out.println("=========================================");

        sc.close();
    }

    private static boolean playRound(Scanner sc, Random random) {
        // Corrected random range formula
        int target = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
        int attemptsUsed = 0;
        boolean win = false;

        System.out.println("\nNew round started! I'm thinking of a number between "
                + MIN_RANGE + " and " + MAX_RANGE + ".");

        while (attemptsUsed < MAX_ATTEMPTS && !win) {
            int guess;

            try {
                System.out.print("Attempt " + (attemptsUsed + 1) + "/" + MAX_ATTEMPTS + " - Enter your guess: ");
                guess = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("That's not a valid number. Please try again.");
                sc.nextLine(); // clear bad input
                continue; // does not consume an attempt
            }

            attemptsUsed++;

            if (guess == target) {
                System.out.println("Correct! You guessed it in " + attemptsUsed + " attempt(s). 🎉");
                win = true;
            } else if (guess > target) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }
        }

        if (!win) {
            System.out.println("Out of attempts! The number was: " + target);
        }

        return win;
    }
}
