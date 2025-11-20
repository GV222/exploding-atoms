package com.example.explodingatoms;

public class Player {

    private final boolean isRed;
    private int score;

    public Player(boolean isRed) {
        this.isRed = isRed;
        this.score = 0;
    }

    public boolean isRed() {
        return isRed;
    }

    public String getColor() {
        return isRed ? "#ffcccc" : "#ccccff";
    }

    public String getName() {
        return isRed ? "cerveny" : "modry";
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
