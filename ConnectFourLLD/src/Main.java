import dto.Player;
import enums.DiscColor;
import service.Game;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Player playerA = new Player("Hanshul", DiscColor.RED);
        Player playerB = new Player("Harshita", DiscColor.YELLOW);
        Game game = new Game(playerA, playerB);
        game.makeMove(6, playerA);
        game.makeMove(6, playerB);
        game.makeMove(5, playerA);
        game.makeMove(5, playerB);
        game.makeMove(4, playerA);
        game.makeMove(4, playerB);
        game.makeMove(3, playerA);
        System.out.println(game.getGameState());
        System.out.println(game.getCurrentPlayer());
        System.out.println(game.getWinner());

        System.out.println(game.getBoard());
    }
}


/*
[[null, null, null, null, null, null, null],
 [null, null, null, null, null, null, null],
 [null, null, null, null, null, null, null],
 [null, null, null, null, null, null, null],
 [null, null, null, null, YELLOW, YELLOW, YELLOW],
 [null, null, null, RED, RED, RED, RED]]
*/