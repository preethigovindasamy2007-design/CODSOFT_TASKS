
import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("Welcome to Number Guessing Game!");

        do {
            int number = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 5;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! You won!");
                    score++;
                    break;
                }
                else if (guess > number) {
                    System.out.println("Too High! Try again.");
                }
                else {
                    System.out.println("Too Low! Try again.");
                }

                attempts--;
                System.out.println("Attempts left: " + attempts);
            }

            if (guess != number) {
                System.out.println("You lost!");
                System.out.println("Correct number was: " + number);
            }

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nYour Score: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}
