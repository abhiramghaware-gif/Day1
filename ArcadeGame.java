import java.util.Random;
import java.util.Scanner;

public class ArcadeGame {
    public static String playRound(String playerMove, String computerMove) {
        if (playerMove.equalsIgnoreCase(computerMove)) return "Draw";
        if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equals("Scissors")) ||
            (playerMove.equalsIgnoreCase("Paper") && computerMove.equals("Rock")) ||
            (playerMove.equalsIgnoreCase("Scissors") && computerMove.equals("Paper"))) {
            return "Player Wins";
        }
        return "Computer Wins";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] options = {"Rock", "Paper", "Scissors"};
        int wins = 0, losses = 0, draws = 0;
        int n = 5;

        System.out.println("Round | Player Move | Computer Move | Result");
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter move (Rock/Paper/Scissors): ");
            String playerMove = scanner.nextLine();
            String computerMove = options[random.nextInt(3)];
            
            String result = playRound(playerMove, computerMove);
            if (result.equals("Player Wins")) wins++;
            else if (result.equals("Computer Wins")) losses++;
            else draws++;

            System.out.println("Round " + i + " Player: " + playerMove + ", Computer: " + computerMove + " | " + result);
        }

        double winPercentage = ((double) wins / n) * 100;
        System.out.printf("Final Summary (after %d rounds) | Wins: %d | Losses: %d | Draws: %d | Win %% = %.1f%%\n", 
                          n, wins, losses, draws, winPercentage);
        scanner.close();
    }
}
