import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class Main {
    
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int randomNumber;
        int numOfGuesses;
        int attempts = 0;
        int guess;
         randomNumber = random.nextInt(1, 101);
        
        System.out.println("WELCOME TO A NUMBER GUESSING GAME!");
        System.out.println();

        try{
            do{
            System.out.println("Please guess a number between 1 and 100");
        System.out.print("Enter a guess: ");

        guess = scanner.nextInt();
        attempts++;
       

        if(guess < randomNumber){
            System.out.println("Too low!");
        }
        else if(guess > randomNumber){
            System.out.println("Too high!");
        }
        else{
            System.out.println("Congratulations you guessed right!");
        }
        }
        while(guess != randomNumber);
        }
        catch(InputMismatchException e){
            System.out.println("Please enter a number!");
        }
        
        



        scanner.close();



    }
}
