package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class PlayerCreation {
    Scanner scanner = new Scanner(System.in);

    /**
     * Method to create a new player
     * Stores player into array using enhanced for loop
     */
    public void createPlayer() {
        String name;
        double handicap;
        ArrayList<Player> players = new ArrayList<>();
        System.out.println("Type number of players: ");
        int playerCount = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < playerCount; i++) {
            System.out.println("Enter name: ");
            name = scanner.nextLine();
            System.out.println("Enter handicap: ");
            handicap = scanner.nextDouble();
            scanner.nextLine();
            Player player = new Player(name, handicap);
            players.add(player);
        }

        for (Player p : players) {
            System.out.println("Name: " + p.name + "\nHandicap: " + p.handicap);
            System.out.println();
        }
    }
}
