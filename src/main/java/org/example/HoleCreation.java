package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class HoleCreation {

    public void createHole(){
        Scanner scanner = new Scanner(System.in);
        int holeNo;
        int par;
        ArrayList<Hole> holes = new ArrayList<>();
        System.out.println("Are you playing 9 or 18 holes today?");
        int answer = scanner.nextInt();
        scanner.nextLine();
        if (answer == 9) {
            System.out.println("You have chosen 9 holes.");
        }
        if (answer == 18) {
            System.out.println("You have chosen 18 holes.");
        }

        for (int i = 0; i < answer; i++){
            System.out.println("Enter hole number: ");
            holeNo = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter hole par: ");
            par = scanner.nextInt();
            scanner.nextLine();
            Hole hole = new Hole(holeNo, par);
            holes.add(hole);
        }

        for (Hole h : holes) {
            System.out.println("\n" + "Hole number: " + h.holeNo + "\nPar: " + h.par);
        }
    }


}
