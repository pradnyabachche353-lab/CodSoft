import java.util.Random;
import java.util.Scanner;

public class Numbergame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int playAgain;
        int gamesPlayed = 0;
        int gamesWon = 0;

        System.out.println("====================================");
        System.out.println("      WELCOME TO NUMBER GAME");
        System.out.println("====================================");

        do {

            gamesPlayed++;

            int randomNumber = random.nextInt(100) + 1;
            int maxAttempts = 5;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\nI have chosen a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == randomNumber) {

                    guessed = true;
                    gamesWon++;

                    int score = (maxAttempts - attempts + 1) * 10;

                    System.out.println("\nCongratulations!");
                    System.out.println("You guessed the correct number.");
                    System.out.println("Attempts: " + attempts);
                    System.out.println("Score: " + score);

                    break;
                }

                else if (guess < randomNumber) {
                    System.out.println("Too Low!");
                }

                else {
                    System.out.println("Too High!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessed) {
                System.out.println("\nGame Over!");
                System.out.println("You have used all attempts.");
                System.out.println("The correct number was: " + randomNumber);
                System.out.println("Score: 0");
            }

            System.out.println("\n========== GAME SUMMARY ==========");
            System.out.println("Games Played : " + gamesPlayed);
            System.out.println("Games Won    : " + gamesWon);
            System.out.println("Games Lost   : " + (gamesPlayed - gamesWon));

            System.out.println("\nDo you want to play again?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.print("Enter your choice: ");

            playAgain = sc.nextInt();

        } while (playAgain == 1);

        System.out.println("\n====================================");
        System.out.println("Thank you for playing!");
        System.out.println("Have a great day!");
        System.out.println("====================================");

        sc.close();
    }
}