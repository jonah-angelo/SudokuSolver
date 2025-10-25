// Jonah Angelo
// CS 143
// HW #1: Sudoku #1
// This program instantiates a sudoku board and prints it with error handling
import java.io.IOException;

 /**
     * Instantiates and prints game board
     * Preconditions:
     *  - The file is of the correct format
     *
     * Postconditions:
     *  - The board is printed
     **/
public class PlaySudoku {
    public static void main(String[] args) {
        String path = "/Users/jonahangelo/Desktop/data1-1-1.sdk";
        try {
            SudokuBoard board = new SudokuBoard(path);
            System.out.println(board);
            } catch (IllegalArgumentException e) {
                System.err.println("Input format problem: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Could not read file: " + e.getMessage());
            }
    }
    
    /* Output: 
     * 
        2**|1*5|**3
        *54|***|71*
        *1*|2*3|*8*
        ---+---+---
        6*2|8*7|3*4
        ***|***|***
        1*5|3*9|8*6
        ---+---+---
        *2*|7*1|*6*
        *81|***|24*
        7**|4*2|**1
     * 
     */
    
}