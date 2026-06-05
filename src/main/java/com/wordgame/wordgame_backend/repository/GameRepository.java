package com.wordgame.wordgame_backend.repository;

import com.wordgame.wordgame_backend.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    Game findByRoomCode(String roomCode);
}