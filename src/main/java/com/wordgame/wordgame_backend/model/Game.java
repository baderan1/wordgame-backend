package com.wordgame.wordgame_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomCode;
    private String secretWord;
    private String status; // "waiting", "active", "finished"
    private int attempts;
}