// java
import java.util.Scanner;

public class Main {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String [ROWS][COLS];

    private static void clearBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = " ";
            }
        }
    }

    private static void display() {
        System.out.println();
        System.out.println("   1   2   3");
        for (int i = 0; i < ROWS; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < COLS; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < COLS - 1) System.out.print("|");
            }
            System.out.println();
            if (i < ROWS - 1) System.out.println("  ---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col)  {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player){
        // Check rows
        for (int i = 0; i < ROWS; i++) {
            if (board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)) {
                return true;
            }
        }
        // Check columns
        for (int j = 0; j < COLS; j++) {
            if (board[0][j].equals(player) && board[1][j].equals(player) && board[2][j].equals(player)) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int j = 0; j < COLS; j++) {
            if (board[0][j].equals(player) && board[1][j].equals(player) && board[2][j].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int i = 0; i < ROWS; i++) {
            if (board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isTie() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (board[i][j].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            clearBoard();
            String player = "X"; // X always starts
            int moveCounter = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int rowIndex, colIndex;
                // get valid coordinates and ensure the chosen cell is empty
                while (true) {
                    int row;
                    int col;
                    do {
                        row = SafeInput.getInt(sc, "Player " + player + " - Enter row (1-3)");
                    } while (row < 1 || row > 3);

                    do {
                        col = SafeInput.getInt(sc, "Player " + player + " - Enter col (1-3)");
                    } while (col < 1 || col > 3);

                    rowIndex = row - 1;
                    colIndex = col - 1;

                    if (!isValidMove(rowIndex, colIndex)) {
                        System.out.println("That space is already taken. Try again.");
                    } else {
                        break;
                    }
                }

                // record move
                board[rowIndex][colIndex] = player;
                moveCounter++;

                // check for win (possible starting at move 5) or tie
                if (moveCounter >= 5 && isWin(player)) {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                } else if (moveCounter >= 9 && isTie()) {
                    display();
                    System.out.println("The game is a tie!");
                    gameOver = true;
                } else {
                    // toggle player
                    player = player.equals("X") ? "O" : "X";
                }
            }

            String resp = SafeInput.getNonZeroLenString(sc, "Play again? (Y/N)");
            playAgain = resp.trim().toLowerCase().charAt(0) == 'y';
        }

        sc.close();
        System.out.println("Thanks for playing.");
    }
}
