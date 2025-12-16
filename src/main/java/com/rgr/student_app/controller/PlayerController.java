package com.rgr.student_app.controller;

import com.rgr.student_app.entity.Player;
import com.rgr.student_app.repository.PlayerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
public class PlayerController {

    @Autowired
    private PlayerRepository playerRepository;

    @GetMapping("/players")
    public String listPlayers(Model model) {
        log.info("Request: List all players");
        model.addAttribute("players", playerRepository.findAll());
        return "players";
    }

    @GetMapping("/players/new")
    public String createPlayerForm(Model model) {
        Player player = new Player();
        model.addAttribute("player", player);
        return "create_player";
    }

    @PostMapping("/players/save")
    public String savePlayer(@ModelAttribute("player") Player player) {
        log.info("Request: Save player " + player.getLast_name());
        playerRepository.save(player);
        return "redirect:/players";
    }

    @GetMapping("/players/edit/{id}")
    public String editPlayerForm(@PathVariable Integer id, Model model) {
        Player player = playerRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid player Id:" + id));
        model.addAttribute("player", player);
        return "edit_player";
    }

    @PostMapping("/players/update/{id}")
    public String updatePlayer(@PathVariable Integer id, @ModelAttribute("player") Player player) {
        log.info("Request: Update player ID " + id);
        player.setId(id);
        playerRepository.save(player);
        return "redirect:/players";
    }

    @GetMapping("/players/delete/{id}")
    public String deletePlayer(@PathVariable Integer id) {
        log.info("Request: Delete player ID " + id);
        playerRepository.deleteById(id);
        return "redirect:/players";
    }
}