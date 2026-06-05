package com.wordgame.wordgame_backend.service;

import com.wordgame.wordgame_backend.model.Game;
import com.wordgame.wordgame_backend.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    private static final List<String> WORDS = List.of(
            "apple", "beach", "clock", "dance", "eagle",
            "flame", "grape", "house", "ivory", "jungle"
    );

    public Game createGame(String secretWord) {
        Game game = new Game();
        game.setRoomCode(generateRoomCode());
        game.setSecretWord(secretWord);
        game.setStatus("waiting");
        game.setAttempts(0);
        return gameRepository.save(game);
    }

    public Game getGameByRoomCode(String roomCode) {
        return gameRepository.findByRoomCode(roomCode);
    }

    public String makeGuess(String roomCode, String guess) {
        Game game = gameRepository.findByRoomCode(roomCode);
        if (game == null) return "Game not found";
        if (!game.getStatus().equals("active")) return "Game is not active";

        game.setAttempts(game.getAttempts() + 1);

        if (guess.equalsIgnoreCase(game.getSecretWord())) {
            game.setStatus("finished");
            gameRepository.save(game);
            return "Correct! You won in " + game.getAttempts() + " attempts!";
        }

        gameRepository.save(game);
        return "Wrong guess! Try again.";
    }

    private String generateRoomCode() {
        return String.valueOf((int)(Math.random() * 9000) + 1000);
    }

    public Game startGame(String roomCode) {
        Game game = gameRepository.findByRoomCode(roomCode);
        if (game == null) return null;
        game.setStatus("active");
        return gameRepository.save(game);
    }

    public Game joinGame(String roomCode) {
        Game game = gameRepository.findByRoomCode(roomCode);
        if (game == null) return null;
        if (!game.getStatus().equals("waiting")) return null;
        game.setStatus("active");
        return gameRepository.save(game);
    }
}