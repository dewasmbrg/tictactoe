package com.fwdbackend.tictactoe.service;

import com.fwdbackend.tictactoe.model.Board;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;


@Service
@SessionScope
public class GameService {
    private Board board;

    public Board startNewGame(int boardSize, int winningSize) {
        this.board = new Board(boardSize, winningSize);
        return board;
    }

    public Board getBoard() {
        return board;
    }

    public boolean makeMove(int row, int col) {
        if (board == null) {
            throw new IllegalStateException("Game belum dimulai");
        }
        return board.makeMove(row, col);
    }
}