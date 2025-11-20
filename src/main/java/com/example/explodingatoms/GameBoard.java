package com.example.explodingatoms;



public class GameBoard {

    private final int rows;
    private final int cols;
    private final Cell[][] gameBoard;

    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        gameBoard = new Cell[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                gameBoard[i][j] = new Cell();
            }
        }
    }

    public Cell getCell(int row, int col) {
        return gameBoard[row][col];
    }

    private boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    private int maxAtoms(int r, int c) {
        int maxAtomsNumber = 4;
        if (r == 0 || r == rows - 1){
            maxAtomsNumber--;
        }
        if (c == 0 || c == cols - 1){
            maxAtomsNumber--;
        }
        return maxAtomsNumber;
    }

    public boolean addAtom(int row, int col, Player player) {
        Cell cell = getCell(row, col);

        if (!cell.isEmpty() && cell.getOwner() != player) {
            return false;
        }

        cell.setOwner(player);
        cell.setAtoms(cell.getAtoms() + 1);
        resolveExplosions(row, col, player);
        return true;
    }

    private void resolveExplosions(int r, int c, Player player) {
        Cell cell = getCell(r, c);
        int critical = maxAtoms(r, c);

        if (cell.getAtoms() >= critical) {
            cell.setAtoms(cell.getAtoms() - critical);

            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (inBounds(nr, nc)) {
                    Cell n = getCell(nr, nc);
                    n.setOwner(player);
                    n.setAtoms(n.getAtoms() + 1);
                    resolveExplosions(nr, nc, player);
                }
            }
        }
    }

    public Player getWinner() {
        boolean red = false;
        boolean blue = false;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Player owner = gameBoard[r][c].getOwner();
                if (owner != null) {
                    if (owner.isRed()) red = true;
                    else blue = true;
                }
            }
        }

        if (red && !blue) return new Player(true);
        if (blue && !red) return new Player(false);
        return null;
    }

    public void reset() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                gameBoard[r][c].setAtoms(0);
                gameBoard[r][c].setOwner(null);
            }
        }
    }
}
