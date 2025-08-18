package controller;

import model.Player;
import view.Playerview;

import java.util.ArrayList;
import java.util.List;

public class Playercontroller {
    private List<Player> players;
    private Playerview view;

    public Playercontroller() {
        this.players = new ArrayList<Player>();
        this.view = new Playerview();
    }

    // Add a new player
    public void addPlayer(Player player) {
        players.add(player);
    }

    // Update stats by ID
    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(p.getRuns() + runs);
                p.setWickets(p.getWickets() + wickets);
                System.out.println("✅ Stats updated for Player ID: " + id);
                return;
            }
        }
        System.out.println("❌ Player with ID " + id + " not found.");
    }

    // Display all players
    public void showAllPlayers() {
        view.displayAllPlayers(players);
    }

    // Display all players from a specific team
    public void showTeam(String teamName) {
        view.displayTeam(players, teamName);
    }

    // Display a single player by ID
    public void showPlayerById(int id) {
        for (Player p : players) {
            if (p.getId() == id) {
                view.displayPlayer(p);
                return;
            }
        }
        System.out.println("❌ Player with ID " + id + " not found.");
    }

    // Get and display the top scorer
    public void showTopScorer() {
        Player topScorer = null;
        int maxRuns = -1;

        for (Player p : players) {
            if (p.getRuns() > maxRuns) {
                maxRuns = p.getRuns();
                topScorer = p;
            }
        }

        if (topScorer != null) {
            view.displayTopScorer(topScorer);
        } else {
            System.out.println("No players available.");
        }
    }

    // Get and display the top wicket taker
    public void showTopWicketTaker() {
        Player topWicketTaker = null;
        int maxWickets = -1;

        for (Player p : players) {
            if (p.getWickets() > maxWickets) {
                maxWickets = p.getWickets();
                topWicketTaker = p;
            }
        }

        if (topWicketTaker != null) {
            view.displayTopWicketTaker(topWicketTaker);
        } else {
            System.out.println("No players available.");
        }
    }
}
