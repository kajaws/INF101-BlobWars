package inf101.sem2.game.games;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import inf101.grid.Location;
import inf101.grid.Move;
import inf101.sem2.GUI.DummyGraphics;
import inf101.sem2.game.Game;
import inf101.sem2.game.TestGame;
import inf101.sem2.player.Player;

public class BlobWarsTest extends TestGame{
    BlobWars game;

    @BeforeEach
	protected void init() {
		super.init();
		game = new BlobWars(new DummyGraphics(), player1, player2);
		assertEquals(player1,game.getCurrentPlayer());
	}


    @Override
    public Game<?> getGame() {
        return game;
    }


    @Test
	void canConstruct() {
		assertEquals("Blob Wars", game.getName());
		BlobWars game2 = new BlobWars(game.getGraphics(), game.players());
		assertEquals("Blob Wars", game2.getName());
		boolean lik = game.getGameBoard().equals(game2.getGameBoard());
		assertTrue(lik);
	}

	@Test
	void RestartTest() {
		game.makeMove(new Move(new Location(0, 0), new Location(0, 1)));
		assertEquals(player1, getPlayer(0, 1));
	}
	
	Player getPlayer(int row, int col) {
		return game.getGameBoard().get(new Location(0, 1));
	}


	@Test
	void startsWith4pieces() {
		assertEquals(player1,game.getGameBoard().get(new Location(0, 0)));
		assertEquals(player2,game.getGameBoard().get(new Location(7, 0)));
		assertEquals(player2,game.getGameBoard().get(new Location(7, 7)));
		assertEquals(player1,game.getGameBoard().get(new Location(0, 7)));
	}


	@Test
	void CopyTest() {
		TestGame.testCopy(game);
		assertTrue(Arrays.equals("test".getBytes(),"test".getBytes()));
	}


	@Test 
	void makeMoveTest() {
		Location from = new Location(0, 0);
		Location to = new Location(0, 1);
		Move move = new Move(from, to);

		assertTrue(game.validMove(move));
		game.makeMove(move);
		game.nextPlayer();
		assertEquals(player1, game.getGameBoard().get(from));
		assertEquals(player1, game.getGameBoard().get(to));
		assertEquals(player2, game.getCurrentPlayer());
	}


	@Test 
	void isWinnerTest() {
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(0, 0), new Location(2, 0)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(7, 0), new Location(5, 0)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 0), new Location(3, 0)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(5, 0), new Location(4, 0)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 0), new Location(2, 1)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(4, 0), new Location(3, 1)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(0, 7), new Location(2, 7)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(7, 7), new Location(5, 7)));
		assertFalse(game.gameOver());
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 7), new Location(3, 7)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(5, 7), new Location(3, 6)));
		game.nextPlayer();
		assertTrue(game.isWinner(player2));
		assertFalse(game.isWinner(player1));
	}

	
	@Test 
	void gameOverTest(){
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(0, 0), new Location(2, 0)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(7, 0), new Location(5, 0)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 0), new Location(3, 0)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(5, 0), new Location(4, 0)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 0), new Location(2, 1)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(4, 0), new Location(3, 1)));
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(0, 7), new Location(2, 7)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(7, 7), new Location(5, 7)));
		assertFalse(game.gameOver());
		game.nextPlayer();
		assertEquals(player1,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(2, 7), new Location(3, 7)));
		game.nextPlayer();
		assertEquals(player2,game.getCurrentPlayer());
		game.makeMove(new Move(new Location(5, 7), new Location(3, 6)));
		assertFalse(game.gameOver());
		game.nextPlayer();
		assertTrue(game.gameOver());
		assertEquals(-9, game.score(player1));
		assertEquals(9, game.score(player2));
	}


	@Test
	void validMoveTest(){
		assertTrue(game.validMove(new Move(new Location(0, 0), new Location(0, 1))));
		assertTrue(game.validMove(new Move(new Location(4, 5), new Location(4, 7))));
		assertFalse(game.validMove(new Move(new Location(0, 0), new Location(0, 3))));
		assertFalse(game.validMove(new Move(new Location(5, 5), new Location(7,7))));
	}


	@Test
	void GetPossibleMovesTest() {
		List<Move> possibleMoves = game.getPossibleMoves();

		for (Move move : possibleMoves ) {
			assertTrue(game.validMove(move));
		}
		assertEquals(16, possibleMoves.size());


		game.makeMove(new Move(new Location(0, 0), new Location(0, 1)));
		List<Move> newPossibleMoves = game.getPossibleMoves();

		for(Move move : newPossibleMoves) {
			assertTrue(game.validMove(move));
		}
		assertEquals(25, newPossibleMoves.size());

	}


	@Test
	void FirstMoveNumPiecesTest() {
		Move move = player1.getMove(game);
		game.makeMove(move);
		game.nextPlayer();
		assertEquals(3,game.getGameBoard().countPieces(player1));
		assertEquals(2,game.getGameBoard().countPieces(player2));
		move = player2.getMove(game);
		game.makeMove(move);
		assertEquals(3,game.getGameBoard().countPieces(player1));
		assertEquals(2,game.getGameBoard().countPieces(player2));
	}
}
