package com.example.tictactoe.controller;

import com.example.tictactoe.model.Player;
import com.example.tictactoe.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@CrossOrigin(origins = "*")  // Allow requests from any origin (frontend)
@RestController
@RequestMapping("/api/results")
public class PlayerController {

    @Autowired
    private PlayerRepository repository;

    @PostMapping("/save")
    public Player saveResult(@RequestBody Player result) {
        // Add timestamps
        result.setWinTime(LocalDateTime.now());
        result.setLoseTime(LocalDateTime.now());
        return repository.save(result);
    }

    @GetMapping("/all")
    public Iterable<Player> getAllResults() {
        return repository.findAll();
    }
}
