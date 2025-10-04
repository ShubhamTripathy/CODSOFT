import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int lower = 1;
        int upper = 100;
        int maxAttempts = 7;  
        int score = 0;
        int round = 1;

        System.out.println("Welcome to the Number Guessing Game!");

        boolean playAgain = true;

        while (playAgain) {
            System.out.println("\n--- Round " + round + " ---");
            int numberToGuess = rand.nextInt(upper - lower + 1) + lower;
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false;

            System.out.println("Guess the number between " + lower + " and " + upper);
            System.out.println("You have " + maxAttempts + " attempts!");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid integer!");
                    sc.next(); 
                    continue;
                }

                int guess = sc.nextInt();

                if (guess == numberToGuess) {
                    System.out.println("Correct! You guessed the number!");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                attemptsLeft--;
                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts! The correct number was: " + numberToGuess);
            }

            System.out.println("Your current score: " + score);

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = sc.next().trim().toLowerCase();

            if (!response.equals("yes") && !response.equals("y")) {
                playAgain = false;
            } else {
                round++;
            }
        }

        System.out.println("\nThanks for playing! ");
        System.out.println("Your final score: " + score);

        sc.close();
    }
}
