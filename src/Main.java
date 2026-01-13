import java.util.Random;
import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner console = new Scanner(System.in);

            System.out.println("Welcome to Guess the Number!");
            // create a GuessGame object (this is OOP in action)
            GuessGame game = new GuessGame(100); // secret number between 1 and 100

            boolean done = false;
            while (!done) {
                done = game.playRound(console); // call a method on the object
            }

            System.out.println("Thanks for playing!");
            game.test = 1;
            System.out.println(game.test);
        }
    }
