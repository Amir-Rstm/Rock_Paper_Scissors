import java.util.Scanner;

public class Main {

    enum Move {
        ROCK, PAPER, SCISSORS
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Please choose: 1=Rock, 2=Paper, 3=Scissors, 0=Exit");
            int input = scanner.nextInt();

            if (input == 0) {
                System.out.println("Game Over. Thanks for playing!");
                break;
            }

            if (input < 1 || input > 3) {
                System.out.println("Invalid input! Please try again.");
                continue;
            }

            Move playerMove = getPlayerMove(input);
            Move computerMove = getComputerMove();

            System.out.println("Player: " + playerMove);
            System.out.println("Computer: " + computerMove);

            determineWinner(computerMove, playerMove);
            System.out.println("-------------------------");
        }
        scanner.close();
    }

    public static Move getPlayerMove(int input) {
        switch (input) {
            case 1: return Move.ROCK;
            case 2: return Move.PAPER;
            case 3: return Move.SCISSORS;
            default: return null;
        }
    }

    public static Move getComputerMove() {
        int random = (int) (Math.random() * 3);
        switch (random) {
            case 0: return Move.ROCK;
            case 1: return Move.PAPER;
            case 2: return Move.SCISSORS;
            default: return Move.ROCK;
        }
    }

    public static void determineWinner(Move computer, Move player) {
        if (computer == player) {
            System.out.println("It's a tie!");
        } else if ((player == Move.SCISSORS && computer == Move.PAPER) ||
                (player == Move.PAPER && computer == Move.ROCK) ||
                (player == Move.ROCK && computer == Move.SCISSORS)) {
            System.out.println("You Win! ");
        } else {
            System.out.println("Computer Wins! ");
        }
    }
}