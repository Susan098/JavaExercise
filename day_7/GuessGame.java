import java.util.Scanner;

public class GuessGame {

    int num;
    int num2;

  
    GuessGame(int num) {
        this.num = num;
    }
               
    void check() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Enter the number: ");
            num2 = input.nextInt();

            if (num2 > num) {
                System.out.println("Your number " + num2 + " is greater");
            } 
            else if (num2 < num) {
                System.out.println("Your number " + num2 + " is smaller");
            } 
            else {
                System.out.println("Your guess is correct ");
                break; 
            }
        }

        input.close();
    }

    public static void main(String[] args) {
        GuessGame ng = new GuessGame(10);
        ng.check();
    }
}
