package view;

import model.Player;
import java.util.List;

public class Playerview {

    public void displayPlayer(Player player) {
        System.out.println("---------- Player Info ----------");
        System.out.println("ID     : " + player.getId());
        System.out.println("Name   : " + player.getName());
        System.out.println("Team   : " + player.getTeam());
        System.out.println("Role   : " + player.getRole());
        System.out.println("Runs   : " + player.getRuns());
        System.out.println("Wickets: " + player.getWickets());
        System.out.println("---------------------------------");
    }

    public void displayTeam(List<Player> players, String teamName) {
        System.out.println("===== Team: " + teamName + " =====");
        for (Player player : players) {
            if (player.getTeam().equalsIgnoreCase(teamName)) {
                displayPlayer(player);
            }
        }
    }

    public void displayAllPlayers(List<Player> players) {
        System.out.println("===== All Players =====");
        for (Player player : players) {
            displayPlayer(player);
        }
    }

    public void displayTopScorer(Player player) {
        System.out.println("🏏 Top Scorer:");
        displayPlayer(player);
    }

    public void displayTopWicketTaker(Player player) {
        System.out.println("🎯 Top Wicket-Taker:");
        displayPlayer(player);
    }
}
