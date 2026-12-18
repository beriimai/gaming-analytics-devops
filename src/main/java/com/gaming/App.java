package com.gaming;

public class App {
    public static void main(String[] args) {
        String[] players = {"Alpha", "Bravo", "Charlie"};
        int[] matches = {20, 15, 25};
        int[] wins = {12, 7, 18};
        int[] kills = {145, 98, 210};

        System.out.println("=== Gaming Analytics Report (VS Code Demo) ===");
        for (int i = 0; i < players.length; i++) {
            double winRate = (wins[i] * 100.0) / matches[i];
            System.out.printf("Player: %s | Matches: %d | Wins: %d | Kills: %d | Win Rate: %.1f%%%n",
                    players[i], matches[i], wins[i], kills[i], winRate);
        }
    }
}
