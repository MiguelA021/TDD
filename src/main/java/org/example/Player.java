package org.example;

public class Player {
    private String name;
    private int juegos;
    private int score;
    private int sets;

    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.juegos = 0;
        this.sets = 0;
    }
    public int getSets(){
        return this.sets;
    }
    public void setSets(int sets){
        this.sets = sets;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getScoreString() {
        return translate(score);
    }

    public String getName() {
        return this.name;
    }

    public int getJuegos() {
        return this.juegos;
    }

    public void setJuegos(int juegos){
        this.juegos = juegos;
    }

    public void ganador() {
        this.juegos++;
    }

    public void anotar() {
        this.score++;
    }

    private String translate(int playerScore) {
        String resul = "";
        switch (playerScore) {
            case 0:
                resul = "Love";
                break;
            case 1:
                resul = "Fifteen";
                break;
            case 2:
                resul = "Thirty";
                break;
            case 3:
                resul = "Forty";
                break;
            default:
                resul = "";
                break;
        }
        return resul;
    }

    public String toString(){
        return ( this.name + ": " + this.getScoreString() + ", juegos: " + this.getJuegos() + ", sets: " + this.getSets() );
    }
}
