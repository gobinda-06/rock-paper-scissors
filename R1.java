import java.util.Scanner;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String[] choices = {"Rock", "Paper", "Scissors"};
        String playAgain = "yes";

        System.out.println("Welcome to Rock, Paper, Scissors!");

        while(playAgain.equalsIgnoreCase("yes")) {
            System.out.print("Enter your choice (Rock, Paper, Scissors): ");
            String playerChoice = sc.nextLine().toLowerCase();

            // Validate input
            if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
                System.out.println("Invalid choice! Please choose Rock, Paper, or Scissors.");
                continue; // go back to start of loop
            }

            // Computer choice
            String computerChoice = choices[random.nextInt(3)].toLowerCase();
            System.out.println("Computer chose: " + computerChoice);

            // Determine winner
            if(playerChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            } else if(
                (playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                (playerChoice.equals("scissors") && computerChoice.equals("paper"))
            ) {
                System.out.println("You win!");
            } else {
                System.out.println("Computer wins!");
            }

            // Play again
            System.out.print("Do you want to play again? (YES/NO): ");
            playAgain = sc.nextLine().toLowerCase();
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}