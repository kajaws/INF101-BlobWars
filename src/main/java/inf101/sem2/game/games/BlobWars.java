package inf101.sem2.game.games;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import inf101.grid.Location;
import inf101.grid.Move;
import inf101.sem2.GUI.Graphics;
import inf101.sem2.game.Game;
import inf101.sem2.game.GameBoard;
import inf101.sem2.player.Player;

public class BlobWars extends Game<Move> {

    /**
     * Sets how big the board should be with players
     * @param graphics
     * @param p1
     * @param p2
     */
    public BlobWars(Graphics graphics, Player p1, Player p2) {
		super(new GameBoard(8, 8), graphics);
		addPlayer(p1);
		addPlayer(p2);
		initializeBoard();
	}

    /**
     * Sets how big the board should be 
     * @param graphics
     * @param players
     */
	public BlobWars(Graphics graphics, Iterable<Player> players) {
		super(new GameBoard(8, 8), graphics, players);
		initializeBoard();
	}

    /**
     * Place pieces in each corner of the board 
     */
	private void initializeBoard() {
		board.set(new Location(0, 0), getCurrentPlayer());
		board.set(new Location(0, 7), getCurrentPlayer());
		players.nextPlayer();
		board.set(new Location(7, 0), getCurrentPlayer());
		board.set(new Location(7, 7), getCurrentPlayer());
		players.nextPlayer();
	}

    /**
     * Restarts the game and redraws the board 
     */
    public void restart() {
		super.restart();
		initializeBoard();
	}

    
    @Override
    public Game<Move> copy() {
        Game<Move> newGame = new BlobWars(this.graphics, players);
		copyTo(newGame);
		return newGame;
    }

    /**
     * Gets the position it starts with and the position it should end up at.
     * If the list of neighbors does not contain the new position, it should throw an erroe message.
     * If it is to be moved one step, the old piece must be left standing, and if it is moved two, the old one muste be gone.
     */
    @Override
    public void makeMove(Move move) {
        Location from = move.getFrom();
        Location to = move.getTo();

       if(!validMove(move)) {
            throw new IllegalArgumentException("Can't move to location");
       }

       if(board.getLocation(from, 1).contains(to)){
           board.set(to, getCurrentPlayer()); 
           displayBoard();
       }
       else{
           board.movePiece(from, to);
           displayBoard();
       }

       swapAdjacentPieces(to);
       displayBoard();
    }

    /** 
     * This method changes the color of the neighbor pieces, if the neighbors are an enemy
     * @param to
     */
    private void swapAdjacentPieces(Location to) {
        for(Location neighbor : board.getLocation(to, 1)) {
            Player player = board.get(neighbor);
            if(player != null && !player.equals(getCurrentPlayer())) {
                board.swap(neighbor, getCurrentPlayer());
            }
        }
    }
    

    @Override
    public boolean validMove(Move move) {
        Location to = move.getTo();
        Location from = move.getFrom();

        if(board.get(to) != null) {
            return false;
        }
        if(!board.getLocation(from, 2).contains(to)) {
            return false;
        }
        if(!hasCurrentPlayer(from)) {
            return false;
        }
       
        return true;
    }

    

    @Override
    public boolean isWinner(Player player) {
        if (!gameOver())
            return false;
        int count = getGameBoard().countPieces(player);
        for (Player p : players) {
            if (p.equals(player))
                continue;
            if (board.countPieces(p) >= count)
                return false;
        }
        return true;
    }

    /**
     * The game is finished if there are noe more pieces to move
     */
    public boolean gameOver() {
		return getPossibleMoves().isEmpty();
	}

    /**
     * Checks if there anre any possible moves you can make,
     * by checking all the neghbor positions within range 2, and fins out if it is possible to move to them.
     * All the possible moves is added to a list
     */
    @Override
    public List<Move> getPossibleMoves() {
        List<Move> possibleMoves = new ArrayList<>();
        for(Location from : board.locations()){
            if(Objects.equals(board.get(from), getCurrentPlayer())){
                for(Location to : board.getLocation(from, 2)){
                    if(board.get(to) == null) {
                        Move newMove = new Move(from, to);
                        possibleMoves.add(newMove);
                    }
                }
            }
        }
        
        return possibleMoves;
    }

    @Override
    public String getName() {
        return "Blob Wars";
    }


    public int score(Player player) {
		int otherPiecesSum = 0;
		for (Player p : players) {
			if (player.equals(p))
				continue;
			otherPiecesSum += board.countPieces(p);
		}
		int nPlayerPieces = board.countPieces(player);
		return nPlayerPieces - otherPiecesSum;
	}

}

//Diskutert med Mina Tolfsen, Mathilde Nordi og Julie Vestby