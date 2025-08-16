package com.example.tictactoe.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String player1;
    private String player2;

    private String winner;
    private String loser;

    private LocalDateTime winTime;
    private LocalDateTime loseTime;

    public Player() {}

    public Player(String player1, String player2, String winner, String loser, LocalDateTime winTime, LocalDateTime loseTime) {
        this.player1 = player1;
        this.player2 = player2;
        this.winner = winner;
        this.loser = loser;
        this.winTime = winTime;
        this.loseTime = loseTime;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getPlayer1() { return player1; }
    public void setPlayer1(String player1) { this.player1 = player1; }
    public String getPlayer2() { return player2; }
    public void setPlayer2(String player2) { this.player2 = player2; }
    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }
    public String getLoser() { return loser; }
    public void setLoser(String loser) { this.loser = loser; }
    public LocalDateTime getWinTime() { return winTime; }
    public void setWinTime(LocalDateTime winTime) { this.winTime = winTime; }
    public LocalDateTime getLoseTime() { return loseTime; }
    public void setLoseTime(LocalDateTime loseTime) { this.loseTime = loseTime; }
}
