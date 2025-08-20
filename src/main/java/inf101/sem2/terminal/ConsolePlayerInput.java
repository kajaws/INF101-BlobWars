package inf101.sem2.terminal;

import static inf101.sem2.terminal.TerminalInput.readInt;

import java.util.Scanner;

import inf101.grid.Location;
import inf101.grid.Move;
import inf101.sem2.GUI.Input;
import inf101.sem2.game.Game;
import inf101.sem2.player.human.ConsolePlayer;

public class ConsolePlayerInput extends Input {

	/**
	 * The Scanner used to read from the terminal.
	 * We use one single static Scanner for all players
	 * rather than starting a new Scanner as all ConsolePlayers
	 * on the same computer will be typing on the same keyboard.
	 * If this game were to be played over network this might need to change.
	 */
	static Scanner sc = new Scanner(System.in);
	ConsolePlayer player;
	
	public ConsolePlayerInput() {
		super("Terminal input");
	}
	
	public void setPlayer(ConsolePlayer player) {
		this.player = player;
	}
	
	@Override
	public Integer getColumn() {
		System.out.println("Player " + player + " type [Col] to make a move.");
		return readInt(sc);
	}
	
	@Override
	public Location getLocation() {		
		return getLocation("to make a move");
	}

	public Location getLocation(String message) {		
		System.out.println("Player " + player + " type [Row] [Col] "+ message + ".");
		int row = readInt(sc);
		int col = readInt(sc);
		return new Location(row, col);
	}

	/**
	 * Checks if it is a valid move
	 */
	@Override
	public <T> T getMove(Game<T> game) {
		T move = super.getMove(game);

		try {
			while(!game.validMove(move)) {
				System.out.println("Not a valid move. Try again");
				move = super.getMove(game);
			}
		} catch (Exception e) {
			while(!game.validMove(move)) {
				System.out.println("Not a valid move. Try again");
				move = super.getMove(game);
			}
		}
		
		return move;
	}

	/**
	 * Returns message1 and message2
	 */
	public Move getBlobMove() {
		return getBlobMove("Get move from", "Get move to");
	}

	/** 
	 * Input for player about where thay want to move their piece from and to 
	 * @param message1
	 * @param message2
	 * @return a move from the original position to a selected position 
	 */
	public Move getBlobMove(String message1, String message2){
		System.out.println("Player " + player + "type [Row] [Col] " + message1 + ".");
		int RowFrom = readInt(sc);
		int ColFrom = readInt(sc);
		Location moveFrom = new Location(RowFrom, ColFrom);

		System.out.println("Player " + player + "type [Row] [Col] " + message2 + ".");
		int rowTo = readInt(sc);
		int colTo = readInt(sc);
		Location moveTo = new Location(rowTo, colTo);

		return new Move(moveFrom, moveTo);
	}
}
