package com.yurii.pavlenko;

/**
 * Task 10: Calculating prize distribution among teams using division and modulo operators.
 */

public class Task_10_App {
    public static void main(String[] args) {
        // Initializing variables
        int prizes = 15;
        int teams = 4;

        // Calculating results
        int prizesForTeam = prizes / teams;      // Integer division
        int remainingPrizes = prizes % teams;   // Modulo operator (remainder)

        // Outputting results
        System.out.println("Number of prizes for each team: " + prizesForTeam);
        System.out.println("Remaining prizes: " + remainingPrizes);
    }
}