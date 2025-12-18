import java.util.*;

public class Main {
    static char[][] board = new char[10][10];
    static boolean[][] revealed = new boolean[10][10];
    static boolean gameOver = false;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initBoard();
        play();
    }

    static void initBoard() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                board[i][j] = '0';
            }
        }

        Random rand = new Random();
        int placed = 0;
        while (placed < 15) {
            int r = rand.nextInt(10);
            int c = rand.nextInt(10);
            if (board[r][c] != '*') {
                board[r][c] = '*';
                placed++;
            }
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (board[i][j] != '*') {
                    board[i][j] = (char) ('0' + countMines(i, j));
                }
            }
        }
    }

    static int countMines(int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < 10 && c >= 0 && c < 10 && board[r][c] == '*') {
                    count++;
                }
            }
        }
        return count;
    }

    static void reveal(int row, int col) {
        if (row < 0 || row >= 10 || col < 0 || col >= 10) return;
        if (revealed[row][col]) return;

        revealed[row][col] = true;

        if (board[row][col] == '*') {
            gameOver = true;
            return;
        }

        if (board[row][col] == '0') {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i != 0 || j != 0) {
                        reveal(row + i, col + j);
                    }
                }
            }
        }
    }

    static void display(boolean showMines) {
        System.out.print("   ");
        for (int j = 0; j < 10; j++) System.out.print(" " + j + " ");
        System.out.println();
        System.out.println();

        for (int i = 0; i < 10; i++) {
            System.out.print(i + "   ");
            for (int j = 0; j < 10; j++) {
                if (revealed[i][j]) {
                    System.out.print(" " + board[i][j] + " ");
                } else if (showMines && board[i][j] == '*') {
                    System.out.print(" * ");
                } else {
                    System.out.print(" ? ");
                }
            }
            System.out.println();
        }
    }

    static boolean checkWin() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (board[i][j] != '*' && !revealed[i][j]) return false;
            }
        }
        return true;
    }

    static void play() {
        System.out.println("Minesweeper");
        System.out.println("Enter column and row in the x y format");
        System.out.println();

        while (!gameOver && !checkWin()) {
            display(false);
            System.out.println();
            System.out.print("Enter col row (x y format): ");
            String[] parts = scanner.nextLine().trim().split(" ");

            if (parts.length != 2) continue;

            int row = Integer.parseInt(parts[1]);
            int col = Integer.parseInt(parts[0]);

            if (row < 0 || row >= 10 || col < 0 || col >= 10) continue;

            reveal(row, col);
        }

        display(true);
        if (gameOver) System.out.println("Game Over! You hit a mine!");
        else System.out.println("You Won!");
    }
}