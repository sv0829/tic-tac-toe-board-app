import java.util.Random;

public class UC7ComputerMove {

    // Method to display board
    public static void displayBoard(char[][] board) {

        System.out.println("\nBoard:");

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Method to place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Method for computer random move
    public static void computerMove(char[][] board) {

        Random random = new Random();

        int row;
        int col;

        while (true) {

            // Generate random slot
            int slot = random.nextInt(9) + 1;

            // Convert slot to row and column
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            // Check valid move
            if (board[row][col] == '-') {

                placeMove(board, row, col, 'O');

                System.out.println("\nComputer selected slot: " + slot);

                break;
            }
        }
    }

    public static void main(String[] args) {

        // Create board
        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        // Display before move
        displayBoard(board);

        // Computer move
        computerMove(board);

        // Display after move
        displayBoard(board);
    }
}

/*
Branch Name:
uc7-computer-random-move

Commit Message:
Added UC7 functionality for computer random valid move in Tic Tac Toe
*/  