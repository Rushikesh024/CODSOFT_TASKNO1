

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsWon = 0;
        int round = 1;
        String playAgain;

        System.out.println("=================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("=================================");
        System.out.println("Guess a number between 1 and 100.");
        System.out.println("You have 7 attempts to guess it!");

        do {
            int number = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;

            System.out.println("\n---------- ROUND " + round + " ----------");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                int guess;

                try {
                    guess = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer!");
                    continue;
                }

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == number) {
                    System.out.println("Congratulations! Correct Guess!");
                    System.out.println("You guessed it in " + attempts + " attempts.");

                    guessed = true;
                    roundsWon++;

                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;

                    System.out.println("Points earned: " + points);
                    break;
                }

                else if (guess < number) {
                    System.out.println("Too Low! Try a higher number.");
                }

                else {
                    System.out.println("Too High! Try a lower number.");
                }

                System.out.println("Attempts remaining: "
                        + (maxAttempts - attempts));
            }

            if (!guessed) {
                System.out.println("\nSorry! You have used all attempts.");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("\n========== SCOREBOARD ==========");
            System.out.println("Rounds Played : " + round);
            System.out.println("Rounds Won    : " + roundsWon);
            System.out.println("Total Score   : " + totalScore);
            System.out.println("================================");

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.nextLine().trim();

            round++;

        } while (playAgain.equalsIgnoreCase("yes")
                || playAgain.equalsIgnoreCase("y"));

        System.out.println("\n=================================");
        System.out.println("       GAME OVER!");
        System.out.println("=================================");
        System.out.println("Total Rounds Played: " + (round - 1));
        System.out.println("Rounds Won: " + roundsWon);
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}
