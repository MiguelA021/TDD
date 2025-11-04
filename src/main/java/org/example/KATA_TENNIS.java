package org.example;

public class KATA_TENNIS {
    public static void main(String[] args) {
        Player player = new Player("alcaraz");
        Player player2 = new Player("nadal");
        TennisGameScoring tennisGameScoring = new TennisGameScoring(player, player2);
        while (!tennisGameScoring.getFinished()){        }
    }
}
