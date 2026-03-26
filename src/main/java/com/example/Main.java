package com.example;
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static final int ROWS = 10;
    public static final int COLUMNS = 10;
    static Random rand = new Random();

    static void main() {
        int[][] board = new int[ROWS][COLUMNS];

        boolean isPlayerTurn = true;
        Scanner scanner = new Scanner(System.in);
        int lastMoveX = 0;
        int lastMoveY = 0;
        while(true) {
            printBoard(board);

            int selectedX;
            int selectedY;
            boolean endGame = false;
            if(isPlayerTurn) {
                while (true) {
                    String input = scanner.nextLine();
                    String[] parts = input.split(",\\s*");
                    if (parts.length != 2) {
                        System.out.println("Incorrect move format, try again");
                        continue;
                    }
                    selectedX = Integer.parseInt(parts[0]);
                    selectedY = Integer.parseInt(parts[1]);

                    if (selectedX == -1 && selectedY == -1) {
                        endGame = true;
                        break;
                    }
                    if (isMoveInvalid(board, selectedX, selectedY)) {
                        System.out.println("Move not allowed, try again");
                        continue;
                    }
                    break;
                }
                lastMoveX = selectedX;
                lastMoveY = selectedY;
            } else {
                int[] move = computerMove(board, lastMoveX, lastMoveY);
                selectedX = move[0];
                selectedY = move[1];
            }
            if(endGame)
            {
                break;
            }
            setBoardField(board, selectedX, selectedY, isPlayerTurn);

            isPlayerTurn = !isPlayerTurn;
        }
    }
    static void setBoardField(int[][] board, int selectedX, int selectedY, boolean isPlayerTurn) {
        board[selectedX][selectedY] = isPlayerTurn ? 1 : 2;
    }
    static boolean isMoveInvalid(int[][] board, int selectedX, int selectedY)
    {
        if (selectedX < 0 || selectedY < 0) return true;

        if (selectedX >= ROWS || selectedY >= COLUMNS) return true;

        return (board[selectedX][selectedY] != 0);
    }
    static boolean isMoveInsideTheBoard(int moveX, int moveY){
        if (moveX < 0 || moveY < 0) return false;

        if (moveX >= ROWS || moveY >= COLUMNS) return false;

        return true;
    }
    static int[] computerMove(int[][] board, int lastMoveX, int lastMoveY){
        int[][] directions = {
                {-1,-1}, {-1,0}, {-1, 1},
                {0, -1},         {0, 1},
                {1, -1}, {1, 0}, {1, 1}
        };
        // Play opposite
        for(int d[] : directions){
            int x = lastMoveX + d[0];
            int y = lastMoveY + d[1];

            if(isMoveInsideTheBoard(x, y) && board[x][y] == 1){
                int oppositeX = lastMoveX - d[0];
                int oppositeY = lastMoveY - d[1];
                if(board[oppositeX][oppositeY] == 0)
                    return new int[]{oppositeX, oppositeY};
            }
        }
        // Play next to player
        for(int d[] : directions){
            int x = lastMoveX + d[0];
            int y = lastMoveY + d[1];
            if(isMoveInsideTheBoard(x, y) && board[x][y] == 0){
                return new int[]{x, y};
            }
        }
        // Play random
        while (true) {
            int x = rand.nextInt(ROWS);
            int y = rand.nextInt(COLUMNS);
            if (board[x][y] == 0){
                return new int[]{x, y};
            }
        }
    }
    static void printBoard(int[][] board){
        for (int i = 0; i < ROWS; i++)
        {
            for (int j = 0; j < COLUMNS; j++)
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
