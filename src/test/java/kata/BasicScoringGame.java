package kata;

import org.example.Player;
import org.example.TennisGameScoring;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static junit.framework.Assert.assertEquals;

public class BasicScoringGame {
    static Stream<ScoreGames> scores() {
        return Stream.of(
                new ScoreGames(0, 0, "Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(0, 1, "Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Fifteen, juegos: 0, sets: 0"),
                new ScoreGames(0, 2, "Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Thirty, juegos: 0, sets: 0"),
                new ScoreGames(0, 3, "Alcaraz: Love, juegos: 0, sets: 0 - Nadal: Forty, juegos: 0, sets: 0"),
                new ScoreGames(1, 0, "Alcaraz: Fifteen, juegos: 0, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(1, 1, "Alcaraz: Fifteen, juegos: 0, sets: 0 - Nadal: Fifteen, juegos: 0, sets: 0"),
                new ScoreGames(1, 2, "Alcaraz: Fifteen, juegos: 0, sets: 0 - Nadal: Thirty, juegos: 0, sets: 0"),
                new ScoreGames(1, 3, "Alcaraz: Fifteen, juegos: 0, sets: 0 - Nadal: Forty, juegos: 0, sets: 0"),
                new ScoreGames(2, 0, "Alcaraz: Thirty, juegos: 0, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(2, 1, "Alcaraz: Thirty, juegos: 0, sets: 0 - Nadal: Fifteen, juegos: 0, sets: 0"),
                new ScoreGames(2, 2, "Alcaraz: Thirty, juegos: 0, sets: 0 - Nadal: Thirty, juegos: 0, sets: 0"),
                new ScoreGames(2, 3, "Alcaraz: Thirty, juegos: 0, sets: 0 - Nadal: Forty, juegos: 0, sets: 0"),
                new ScoreGames(3, 0, "Alcaraz: Forty, juegos: 0, sets: 0 - Nadal: Love, juegos: 0, sets: 0"),
                new ScoreGames(3, 1, "Alcaraz: Forty, juegos: 0, sets: 0 - Nadal: Fifteen, juegos: 0, sets: 0"),
                new ScoreGames(3, 2, "Alcaraz: Forty, juegos: 0, sets: 0 - Nadal: Thirty, juegos: 0, sets: 0"),
                new ScoreGames(3, 3, "deuce"),
                new ScoreGames(4, 4, "deuce"),
                new ScoreGames(4, 3, "Ventaja de Alcaraz"),
                new ScoreGames(3, 4, "Ventaja de Nadal"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("scores")
    void onScoreShouldReturn(ScoreGames scoreGames) {
        TennisGameScoring tennisGameScoring = new TennisGameScoring(scoreGames.player, scoreGames.player2);
        String result = tennisGameScoring.puntuaciones();
        assertEquals(result, scoreGames.resul);
    }

    private static class ScoreGames {
        Player player;
        Player player2;
        String resul;

        public ScoreGames(int playerOneScore, int playerTwoScore, String resul) {
            this.player = new Player("Alcaraz");
            this.player2 = new Player("Nadal");
            this.player.setScore(playerOneScore);
            this.player2.setScore(playerTwoScore);
            this.resul = resul;
        }
    }

}
