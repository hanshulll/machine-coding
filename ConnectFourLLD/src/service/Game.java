package service;

import dto.Player;
import enums.GameState;

import java.util.Arrays;

public class Game {

    private Player playerA;
    private Player playerB;
    private GameState state;
    private Board board;
    private Player winner;
    private Player currentPlayer;

    public Game(Player playerA, Player playerB) {
        this.playerA = playerA;
        this.playerB = playerB;
        this.state = GameState.IN_PROGRESS;
        this.winner = null;
        this.board = new Board();
        this.currentPlayer = playerA;
    }

    public boolean makeMove(int column, Player player) {
        if (state != GameState.IN_PROGRESS || player != currentPlayer) {
            return false;
        }
        int row = this.board.placeDisc(column, player.getColor());
        if (row == -1) {
            return false;
        }
        if (this.board.checkWin(row, column, player.getColor())) {
            state = GameState.WON;
            winner = player;
        } else if (this.board.isFull()) {
            state = GameState.DRAW;
        } else {
            currentPlayer = (currentPlayer == playerA) ? playerB : playerA;
        }
        return true;
    }

    public String getCurrentPlayer() {
        return currentPlayer.getName();
    }

    public String getGameState() {
        return state.name();
    }

    public String getWinner() {
        if (winner == null) {
            return "No winner yet!";
        }
        return winner.getName();
    }

    public String getBoard() {
        return Arrays.deepToString(board.grid);
    }

}
