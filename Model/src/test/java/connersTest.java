import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class connersTest {
    
    @Test 
    void testSimilarity(){
        SudokuBoard sudokuBoard = new SudokuBoard(new BacktrackingSudokuSolver());

        sudokuBoard.setField(8, 5, 3);
        assertEquals(3, sudokuBoard.getColumn(8).getFields()[5].getValue());
        assertEquals(3, sudokuBoard.getBox(5).getFields()[8].getValue());
    }
}
