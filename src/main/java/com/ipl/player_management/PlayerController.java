package com.ipl.player_management;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updateStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(p.getRuns() + runs);
                p.setWickets(p.getWickets() + wickets);
                break;
            }
        }
    }

    public void showPlayer(int id) {
        for (Player p : players) {
            if (p.getId() == id) {
                view.displayPlayer(p);
                return;
            }
        }
        System.out.println("Player not found.");
    }

    public void showTeam(String team) {
        List<Player> teamPlayers = players.stream()
            .filter(p -> p.getTeam().equalsIgnoreCase(team))
            .collect(Collectors.toList());
        view.displayTeamRoster(team, teamPlayers);
    }

    public void showTopScorer() {
        players.stream()
            .max(Comparator.comparingInt(Player::getRuns))
            .ifPresent(player -> {
                System.out.println("Top Scorer:");
                view.displayPlayer(player);
            });
    }

    public void showTopWicketTaker() {
        players.stream()
            .max(Comparator.comparingInt(Player::getWickets))
            .ifPresent(player -> {
                System.out.println("Top Wicket-Taker:");
                view.displayPlayer(player);
            });
    }
}

