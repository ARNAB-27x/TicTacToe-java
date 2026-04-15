import java.util.Scanner;

public class TicTacToeArnab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };
        boolean playerX = true;

        while (true) {
            printBoard(board);

            char symbol = (playerX) ? 'X' : 'O';
            int boxNumber = getBoxNumber(scanner, symbol);

            if (makeMove(board, boxNumber, symbol)) {
                if (checkWin(board, symbol)) {
                    printBoard(board);
                    System.out.println("Player " + symbol + " wins!");
                    break;
                } else if (isDraw(board)) {
                    printBoard(board);
                    System.out.println("It's a draw!");
                    break;
                }

                playerX = !playerX;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }

        
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static int getBoxNumber(Scanner scanner, char symbol) {
        int boxNumber;
        while (true) {
            System.out.print("Player " + symbol + ", enter the box number (1-9): ");
            boxNumber = scanner.nextInt();
            if (boxNumber >= 1 && boxNumber <= 9) {
                break;
            }
            System.out.println("Invalid input. Please enter a number between 1 and 9.");
        }
        return boxNumber;
    }

    public static boolean makeMove(char[][] board, int boxNumber, char symbol) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == (char) (boxNumber + '0')) {
                    board[i][j] = symbol;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean checkWin(char[][] board, char symbol) {
        
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true; 
            }
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true; 
            }
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true; 
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true; 
        }
        return false;
    }

    public static boolean isDraw(char[][] board) {
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }
        return true; 
    }
}
