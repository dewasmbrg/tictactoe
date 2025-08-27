package com.fwdbackend.tictactoe.controller;

import com.fwdbackend.tictactoe.model.Board;
import com.fwdbackend.tictactoe.service.GameService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/game")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/start")
    public String startGame(@RequestParam(defaultValue = "3") int boardSize,
            @RequestParam(defaultValue = "3") int winningSize,
            Model model) {
        Board board = gameService.startNewGame(boardSize, winningSize);
        model.addAttribute("board", board);
        return "game";
    }

    @PostMapping("/move")
    public String makeMove(@RequestParam int row,
            @RequestParam int col,
            Model model) {
        gameService.makeMove(row, col);
        model.addAttribute("board", gameService.getBoard());
        return "game";
    }

    @GetMapping
    public String getGame(Model model) {
        model.addAttribute("board", gameService.getBoard());
        return "game";
    }

}
