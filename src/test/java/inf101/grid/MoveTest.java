package inf101.grid;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class MoveTest {
    Location from = new Location(0, 0);
    Location to = new Location(2, 2);

    Move move = new Move(from, to);

    @Test
    void getFromTest() {
        assertEquals(from, move.getFrom());
    }

    @Test 
    void getToTest() {
        assertEquals(to, move.getTo());
    }

    @Test
    void toStringTest() {
        assertEquals("(" + from + "," + to + ")", move.toString());
    }
}
