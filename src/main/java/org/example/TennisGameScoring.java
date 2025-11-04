package org.example;

public class TennisGameScoring {
    private Player player;
    private Player player2;
    private boolean finished;

    public TennisGameScoring(Player player, Player player2) {
        this.player = player;
        this.player2 = player2;
        finished = false;
    }

    public boolean getFinished() {
        return this.finished;
    }

    public String puntuaciones() {
        boolean[] exito = {false, false, false};
        StringBuilder sb = new StringBuilder();
        if (!finished) {
            if ((player.getScore() == 3 && player2.getScore() < 3) ||
                    player.getScore() < 3 && player2.getScore() == 3 ||
                    player.getScore() < 3 && player2.getScore() < 3) {
                sb.append(player.toString());
                sb.append(" - ");
                sb.append(player2.toString());
            } else {
                int diferencia = player.getScore() - player2.getScore();
                if (diferencia == 2) {
                    exito[0] = true;
                } else if (diferencia == -2) {
                    exito[1] = true;
                } else if (diferencia == 1) {
                    sb.append("Ventaja de " + player.getName());
                } else if (diferencia == -1) {
                    sb.append("Ventaja de " + player2.getName());
                } else {
                    sb.append("deuce");
                }
            }
            if (exito[0] || exito[1]) {
                String ganado = ganador(player2, player, exito);
                sb.append(ganado);
            }
            if (player.getSets() == 3 || player2.getSets() == 3) {
                finished = true;
            }
        }
        return sb.toString();
    }

    public String ganador(Player player, Player player2, boolean[] exito) {
        StringBuilder sb = new StringBuilder();
        if (exito[0]) {
            player.ganador();
        } else if (exito[1]) {
            player2.ganador();
        }
        player.setScore(0);
        player2.setScore(0);
        int diferenciaJuegos = player.getJuegos() - player2.getJuegos();
        if (player.getJuegos() >= 6 && diferenciaJuegos >= 2) {
            exito[2] = true;
            player.setSets(player.getSets() + 1);
            player.setJuegos(0);
            player2.setJuegos(0);
        } else if (player2.getJuegos() >= 6 && diferenciaJuegos <= -2) {
            exito[2] = true;
            player2.setSets(player2.getSets() + 1);
            player.setJuegos(0);
            player2.setJuegos(0);
        } else {
            sb.append(player.toString() + " - " + player2.toString());
        }
        if (exito[2]) {
            sb.delete(0, sb.length());
            if (player2.getSets() == 3) {
                sb.append(player2.toString()).append(" match finished, " + player2.getName() + " wins");
            } else if (player.getSets() == 3) {
                sb.append(player.toString()).append(" match finished, " + player.getName() + " wins");
            } else {
                sb.append(player.toString() + " - " + player2.toString());
            }
        }
        return sb.toString();
    }


}
