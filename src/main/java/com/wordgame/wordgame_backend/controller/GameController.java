package com.wordgame.wordgame_backend.controller;

import com.wordgame.wordgame_backend.model.Game;
import com.wordgame.wordgame_backend.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/create")
    public Game createGame(@RequestParam(name = "secretWord") String secretWord) {
        return gameService.createGame(secretWord);
    }

    @GetMapping("/{roomCode}")
    public Game getGame(@PathVariable String roomCode) {
        return gameService.getGameByRoomCode(roomCode);
    }

    @PostMapping("/{roomCode}/guess")
    public String makeGuess(@PathVariable String roomCode, @RequestParam String guess) {
        return gameService.makeGuess(roomCode, guess);
    }

    @PostMapping("/{roomCode}/start")
    public Game startGame(@PathVariable String roomCode) {
        return gameService.startGame(roomCode);
    }

    @PostMapping("/{roomCode}/join")
    public Game joinGame(@PathVariable String roomCode) {
        return gameService.joinGame(roomCode);
    }
}