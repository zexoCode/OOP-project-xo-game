public class Board {
    private char[][] board =new char[3][3];

    public Board() {
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                board[i][j]=' ';

    }

    public boolean setCell(int row, int col, char symbol) {
        if(row<0 || col<0 || row>=3 || col>=3 || fullCell(row, col)) return false;

        board[row][col]=symbol;
        return true;

    }

    public boolean fullCell(int row, int col) {
        if(board[row][col]== ' ') return false;
        return true;
    }

    public void clearBoard(){
        new Board();
    }

    public void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(" "+board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2)
                System.out.println("---|---|---");
        }

    }

    public boolean findWiner() {
        for (int i = 0; i < 3; i++)
            if (fullCell(i,0) && board[i][0] == board[i][1]  && board[i][0] == board[i][2]) return true;
            else if (fullCell(0,i) && board[0][i] == board[1][i] && board[0][i]  == board[2][i]) return true;

        if(fullCell(0,0) && board[0][0] == board[1][1] && board[0][0] == board[2][2])return true;
        else if(fullCell(2,0) && board[2][0] == board[1][1] && board[1][1] == board[0][2]) return true;
        return false;
    }
    public boolean fullBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (!fullCell(i,j)) return false;

        return true;
    }
}
