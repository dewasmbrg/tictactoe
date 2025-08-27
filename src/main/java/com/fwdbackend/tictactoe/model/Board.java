package com.fwdbackend.tictactoe.model;

public class Board {
    private final int boardSize;
    private final int winningSize;
    private char[][] grid;
    private Player currentPlayer;
    private boolean gameOver;
    private Player winner;

    public Board(int boardSize, int winningSize) {
        this.boardSize = boardSize;
        this.winningSize = winningSize;
        this.grid = new char[boardSize][boardSize];
        this.currentPlayer = Player.X;
        this.gameOver = false;
        this.winner = null;

        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public int getBoardSize() {
        return boardSize;
    }

    public int getWinningSize() {
        return winningSize;
    }

    public char[][] getGrid() {
        return grid;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getWinner() {
        return winner;
    }

    public boolean makeMove(int row, int col) {
        if (gameOver || grid[row][col] != ' ') {
            return false;
        }
        grid[row][col] = currentPlayer == Player.X ? 'X' : 'O';

        if (checkWinner(row, col)) {
            gameOver = true;
            winner = currentPlayer;
        } else if (isBoardFull()) {
            gameOver = true;
        } else {

            currentPlayer = (currentPlayer == Player.X) ? Player.O : Player.X;
        }
        return true;
    }

    private boolean checkWinner(int row, int col) {
        char symbol = currentPlayer == Player.X ? 'X' : 'O';

        return (countConsecutive(row, col, 0, 1, symbol) + countConsecutive(row, col, 0, -1, symbol) - 1 >= winningSize)
                || //! horizontal
                (countConsecutive(row, col, 1, 0, symbol) + countConsecutive(row, col, -1, 0, symbol)
                        - 1 >= winningSize)
                || //! vertical
                (countConsecutive(row, col, 1, 1, symbol) + countConsecutive(row, col, -1, -1, symbol)
                        - 1 >= winningSize)
                || //! diagonal
                (countConsecutive(row, col, 1, -1, symbol) + countConsecutive(row, col, -1, 1, symbol)
                        - 1 >= winningSize); //! diagonal
    }

    private int countConsecutive(int row, int col, int dRow, int dCol, char symbol) {
        int count = 0;
        int i = row, j = col;
        while (i >= 0 && i < boardSize && j >= 0 && j < boardSize && grid[i][j] == symbol) {
            count++;
            i += dRow;
            j += dCol;
        }
        return count;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (grid[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }
}
