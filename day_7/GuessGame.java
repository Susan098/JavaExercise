import java.util.Scanner;

public class GuessGame {

    int secretNum;
    int num2;

    
    GuessGame(int num) {
        secretNum = num;
    }

    void check() {

        Scanner input = new Scanner(System.in);
        boolean check = true;
        int attempt = 0;

        while (check) {
            System.out.println("Enter the number from 1 to 100");
            num2 = input.nextInt();
            attempt++;

        
            if (num2 == secretNum) {
                System.out.println("Your number " + num2 + " guess is correct 🎉");
                System.out.println("You guessed in " + attempt + " attempts");
                check = false;
            }
            else if (num2 > 60 && num2 < 100) {
                System.out.println("Your number " + num2 + " is closer to the guess number");
            }
            else if (num2 < 20 && num2 > 1) {
                System.out.println("Your number " + num2 + " is too smaller");
            }
            else if (num2 < 50 && num2 > 40) {
                System.out.println("Your number " + num2 + " is smaller");
            }
            else if (num2 < 60 && num2 > 50) {
                System.out.println("Your number " + num2 + " is smaller");
            }
            else if (num2 < 75 && num2 > 70) {
                System.out.println("Your number " + num2 + " is very near to guess number");
            }
            else if (num2 < 80 && num2 > 70) {
                System.out.println("Your number " + num2 + " is near to guess number");
            }
            else {
                System.out.println("Your guess is out of range, try again");
            }
        }
    }

    public static void main(String[] args) {

        
        GuessGame ng = new GuessGame(76);
        ng.check();
    }
}
