package main;

import controller.Playercontroller;
import model.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Playercontroller controller = new Playercontroller();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== IPL Player Management ===");
            System.out.println("1. Add Player");
            System.out.println("2. Show All Players");
            System.out.println("3. Show Player by ID");
            System.out.println("4. Show Team Players");
            System.out.println("5. Update Player Stats");
            System.out.println("6. Show Top Scorer");
            System.out.println("7. Show Top Wicket Taker");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Player ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Player Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Team Name: ");
                    String team = scanner.nextLine();

                    System.out.print("Enter Player Role: ");
                    String role = scanner.nextLine();

                    System.out.print("Enter Runs: ");
                    int runs = scanner.nextInt();

                    System.out.print("Enter Wickets: ");
                    int wickets = scanner.nextInt();

                    Player player = new Player(id, name, team, role, runs, wickets);
                    controller.addPlayer(player);
                    System.out.println("✅ Player added successfully!");
                    break;

                case 2:
                    controller.showAllPlayers();
                    break;

                case 3:
                    System.out.print("Enter Player ID: ");
                    int searchId = scanner.nextInt();
                    controller.showPlayerById(searchId);
                    break;

                case 4:
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();
                    controller.showTeam(teamName);
                    break;

                case 5:
                    System.out.print("Enter Player ID: ");
                    int updateId = scanner.nextInt();
                    System.out.print("Enter Runs to Add: ");
                    int addedRuns = scanner.nextInt();
                    System.out.print("Enter Wickets to Add: ");
                    int addedWickets = scanner.nextInt();
                    controller.updatePlayerStats(updateId, addedRuns, addedWickets);
                    break;

                case 6:
                    controller.showTopScorer();
                    break;

                case 7:
                    controller.showTopWicketTaker();
                    break;

                case 8:
                    System.out.println("Exiting... 👋");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
}
