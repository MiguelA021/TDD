package kata;

import org.example.Player;
import org.example.TennisGameScoring;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static junit.framework.Assert.assertEquals;


public class GamesScores {

    static Stream<ScoreGames> games() {
        return Stream.of(
                new ScoreGames(0, 0,true , false, "Alcaraz: Love, juegos: 1, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(0, 1, false, true,"Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Love, juegos: 2, sets: 0"),
                new ScoreGames(1, 0,true,false,"Alcaraz: Love, juegos: 2, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(1, 1,true,false,"Alcaraz: Love, juegos: 2, sets: 0 - Nadal: Love, juegos: 1, sets: 0"),
                new ScoreGames(1, 2,true,false,"Alcaraz: Love, juegos: 2, sets: 0 - Nadal: Love, juegos: 2, sets: 0"),
                new ScoreGames(1, 3,true,false,"Alcaraz: Love, juegos: 2, sets: 0 - Nadal: Love, juegos: 3, sets: 0"),
                new ScoreGames(9, 7,true,false,"Alcaraz: Love, juegos: 0, sets: 1 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(5, 3, true, false, "Alcaraz: Love, juegos: 0, sets: 1 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(3, 5, false, true,"Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Love, juegos: 0, sets: 1")
        );
    }


    @ParameterizedTest(name = "{0}")
    @MethodSource("games")
    void onScoreShouldReturn(GamesScores.ScoreGames scoreGames) {
        TennisGameScoring tennisGameScoring = new TennisGameScoring(scoreGames.player, scoreGames.player2);
       boolean[] exito = {scoreGames.jugador1, scoreGames.jugador2, false};
        String result = tennisGameScoring.ganador(scoreGames.player, scoreGames.player2,exito );
        assertEquals(result, scoreGames.resul);
    }
    private static class ScoreGames {
        Player player;
        Player player2;
        String resul;
        boolean jugador1;
        boolean jugador2;

        public ScoreGames(int playerOneGames, int playerTwoGames,boolean jugador1, boolean jugador2, String resul) {
            this.player = new Player("Alcaraz");
            this.player2 = new Player("Nadal");
            this.jugador1 = jugador1;
            this.jugador2 = jugador2;
            this.player.setJuegos(playerOneGames);
            this.player2.setJuegos(playerTwoGames);
            this.resul = resul;
        }
    }

}


