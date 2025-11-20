package com.example.explodingatoms;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class GameController implements Initializable {

    @FXML private GridPane grid;
    @FXML private Label currentPlayerLabel;
    @FXML private Label redScoreLabel;
    @FXML private Label blueScoreLabel;

    private GameBoard board;

    private Player redPlayer = new Player(true);
    private Player bluePlayer = new Player(false);
    private Player currentPlayer = redPlayer;

    private final int ROWS = 8;
    private final int COLS = 8;

    private Button[][] buttons;
    private boolean gameOver = false;

    private int turnCount = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        board = new GameBoard(ROWS, COLS);
        buttons = new Button[ROWS][COLS];

        setupGrid();
        updateCurrentPlayerLabel();
        updateScores();
    }

    private void setupGrid() {
        grid.setHgap(2);
        grid.setVgap(2);

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                Button btn = new Button();
                btn.setPrefSize(50, 50);
                btn.setStyle("-fx-background-color: white; -fx-border-color: black;");
                btn.setAlignment(Pos.CENTER);

                final int row = r;
                final int col = c;

                btn.setOnAction(e -> handleClick(row, col));

                buttons[r][c] = btn;
                grid.add(btn, c, r);
            }
        }
    }

    private void handleClick(int r, int c) {
        if (gameOver) return;

        boolean ok = board.addAtom(r, c, currentPlayer);
        if (!ok) return;

        turnCount++;

        refreshView();
        updateScores();

        if (turnCount >= 2) {
            Player winner = board.getWinner();
            if (winner != null) {
                gameOver = true;
                showWinner(winner);
                return;
            }
        }

        currentPlayer = (currentPlayer == redPlayer) ? bluePlayer : redPlayer;
        updateCurrentPlayerLabel();
    }

    private void refreshView() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                Cell cell = board.getCell(r, c);
                Button btn = buttons[r][c];

                if (cell.getAtoms() > 0) {
                    btn.setText(String.valueOf(cell.getAtoms()));
                } else {
                    btn.setText("");
                }

                if (cell.getOwner() == null) {
                    btn.setStyle("-fx-background-color: white; -fx-border-color: black;");
                } else {
                    btn.setStyle("-fx-background-color: " + cell.getOwner().getColor() +
                            "; -fx-border-color: black;");
                }
            }
        }
    }

    private void updateScores() {
        int red = 0;
        int blue = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Cell cell = board.getCell(r, c);
                if (cell.getOwner() == redPlayer) {
                    red += cell.getAtoms();
                } else if (cell.getOwner() == bluePlayer) {
                    blue += cell.getAtoms();
                }
            }
        }

        redPlayer.setScore(red);
        bluePlayer.setScore(blue);

        redScoreLabel.setText("Červený: " + red);
        blueScoreLabel.setText("Modrý: " + blue);
    }

    private void updateCurrentPlayerLabel() {
        currentPlayerLabel.setText("Na tahu: " + currentPlayer.getName());
    }

    private void showWinner(Player winer) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Vítěz");
        a.setHeaderText(null);
        a.setContentText("Vyhrává hráč: " + winer.getName());
        a.showAndWait();
    }

    @FXML
    private void restartGame() {
        board.reset();
        redPlayer.setScore(0);
        bluePlayer.setScore(0);

        currentPlayer = redPlayer;
        gameOver = false;
        turnCount = 0;

        refreshView();
        updateScores();
        updateCurrentPlayerLabel();
    }
}
