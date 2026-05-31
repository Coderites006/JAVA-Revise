import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();


        int secretNum = r.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;


        while(guess != secretNum){
            System.out.println("Guess a number between 1 and 100:");
            guess = sc.nextInt();
            attempts++;
        
         if(guess < secretNum){
            System.out.println("Too low! Try again.");
        } else if(guess > secretNum){
            System.out.println("Too high! Try again.");
        } else {
            System.out.println("Congratulations! You guessed the number in " + attempts + " attempts.");
        }
     }
     sc.close();
    }
}        