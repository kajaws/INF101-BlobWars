package inf101.grid;

public class Move {

    private final Location from;
    private final Location to;

    public Move(Location from, Location to) {
        this.from = from;
        this.to = to;
    }

    /**
     * @return the position the piece is moving from
     */
    public Location getFrom() {
        return from;
    }

    /**
     * @return the position the piece is moving to
     */
    public Location getTo() {
        return to;
    }

    
    public String toString() {
        return "(" + from + "," + to + ")";
    }
    
}

// Diskutert med Mina Tolfsen, Mathilde Nordi og Julie Vestby
