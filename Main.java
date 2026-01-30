import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your players name: ");

        Game game = new Game(new Player(input.next()),new Player(input.next()),new Board());
        game.startGame();

    }
}