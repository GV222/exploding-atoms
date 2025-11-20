package com.example.explodingatoms;

public class Cell {

    private int atoms;
    private Player owner;

    public Cell() {
        this.atoms = 0;
        this.owner = null;
    }

    public int getAtoms() {
        return atoms;
    }

    public void setAtoms(int atoms) {
        this.atoms = atoms;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public boolean isEmpty() {
        return owner == null;
    }
}
