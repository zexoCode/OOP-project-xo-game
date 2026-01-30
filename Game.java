import java.util.Scanner;

public class Game {
    private Player player1, player2;
    private Board board;
    private boolean turn;


    public Game(Player player1, Player player2, Board board) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = board;
        this.turn = true;
    }

    public void startGame(){
        Scanner input = new Scanner(System.in);
        player1.setSymbol('X');
        player2.setSymbol('O');

        while(!board.fullBoard() || !board.findWiner()){
            //to view the board
            board.printBoard();

            if (turn){
                System.out.print(player1.getName()+" enter row and column: ");
                if(!board.setCell(input.nextInt(), input.nextInt(), player1.getSymbol())) {
                    System.out.println("Invalid movement❌");
                    continue;
                }
            }
            else {
                System.out.print(player2.getName() + " enter row and column: ");
                if (!board.setCell(input.nextInt(), input.nextInt(), player2.getSymbol())) {
                    System.out.println("Invalid movement❌");
                    continue;
                }
            }
            if(board.findWiner()){
                if (turn)System.out.println(player1.getName()+" win 🎉");
                else System.out.println(player2.getName()+" win 🎉");
                break;
            }
            else if(board.fullBoard()) {
                System.out.println("The two players tied 🤝");
                break;
            }
            //switch the turn
            turn=!turn;

        }
    }
}
