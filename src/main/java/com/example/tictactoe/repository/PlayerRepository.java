package com.example.tictactoe.repository;

import com.example.tictactoe.model.Player;
import org.springframework.data.repository.CrudRepository;

public interface PlayerRepository extends CrudRepository<Player, Long> {
}
