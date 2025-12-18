import java.util.Scanner;

public class GuessGame {

    int target;
    int tries;

    GuessGame(int target) {
        this.target = target;
        this.tries = 0;
    }

    void playGame() {
        Scanner sc = new Scanner(System.in);
        boolean isGuessed = false;

        while (!isGuessed) {
            System.out.print("Guess the number: ");
            int userGuess = sc.nextInt();
            tries++;

            int gap = Math.abs(userGuess - target);

            if (userGuess == target) {
                System.out.println(" Correct! You found the number.");
                isGuessed = true;
            } else if (userGuess < target) {
                System.out.println("Your guess is smaller.");
            } else {
                System.out.println("Your guess is bigger.");
            }

            if (!isGuessed) {
                if (gap <= 20) {
                    System.out.println(" Extremely close!");
                } else if (gap <= 10) {
                    System.out.println(" Close!");
                } else if (gap <= 60) {
                    System.out.println(" Quite far!");
                } else {
                    System.out.println(" Very far!");
                }
            }
        }

        System.out.println("Total attempts: " + tries);
    }

    public static void main(String[] args) {
        GuessGame game = new GuessGame(50);
        game.playGame();
    }
}

