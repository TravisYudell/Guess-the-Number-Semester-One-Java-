
import java.util.Scanner;
import java.util.Random;

    public class GuessGame {
        // instance variables (state)
        private int secretNumber;
        private int maxNumber;
        private int attempts;
        public int test;

        // constructor
        public GuessGame(int maxNumber) {
            this.maxNumber = maxNumber;
            Random rand = new Random();
            secretNumber = rand.nextInt(maxNumber) + 1; // 1 to maxNumber
            attempts = 0;
            test = 0;
        }

        // one "round" of the game: player makes a guess
        public boolean playRound(Scanner console) {
            System.out.print("Enter your guess (1-" + maxNumber + "): ");
            int guess = console.nextInt();
            attempts++;

            if (guess == secretNumber) {
                System.out.println("🎉 Correct! You got it in " + attempts + " tries.");
                return true; // game over
            } else if (guess < secretNumber) {
                System.out.println("Too low, try again.");
            } else {
                System.out.println("Too high, try again.");
            }
            return false; // keep going
        }
    }
