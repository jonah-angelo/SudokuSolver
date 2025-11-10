// Jonah Angelo
// CS 143
// HW #1: Sudoku #1
// This program will set up the sudoku board layout

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class MySudokuBoard {
    private final int[][] board = new int[9][9];
    /**
     * Constructs a SudokuBoard by reading data from a file.
     * Preconditions:
     *  - The file specified exists
     *  - The file must contain exactly 9 non-empty lines.
     *  - Each line should represent one row of the Sudoku board and contain exactly 9 characters.
     *
     * Postconditions:
     *  - The board's 9x9 array is initialized.
     *  - If the file does not contain exactly 9 non-empty lines, an IllegalArgumentException is thrown.
     *  - If there is an error reading the file, an IOException is thrown.
     **/
     
    public MySudokuBoard(String filePath) {
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(filePath));
        } catch (IOException e) {
            // convert to unchecked so the test doesn't have to handle it
            throw new UncheckedIOException("Failed to read board file: " + filePath, e);
        }

        if (lines.size() != 9) {
            throw new IllegalArgumentException("File must contain 9 non-empty lines");
        }
        
        for (int row = 0; row < 9; row++) { 
            String line = lines.get(row).replaceAll("\\s+", "");
            for (int col = 0; col < 9; col++) {
                char c = line.charAt(col);
                int val= 0;
                if (c == '.' || c == '*' || c == '0') {
                    val = 0;
                } else if (c >= '1' && c <= '9') {
                    val = c - '0';
                } else {
                    val = -1;
                }
                board[row][col] = val;
            }
        }
    }
    
    /**
     * Constructs a SudokuBoard by reading data from a file.
     * Preconditions:
     *  - The board must be valid
     *
     * Postconditions:
     *  - The Method determines if the board is solved by checking to make sure each row, column, and box
     *    include the digits 1-9 without any repeats 
     **/
    public boolean isSolved(){
        if(!isValid()) {
            return false;
        }

        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 1; i <= 9; i++) {
            freq.put(i,0); 
        }

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int val = board[row][col];
                if (val == 0) {
                    return false;
                }
                freq.put(val, freq.get(val) + 1);
            }
        }

        for (int i = 1; i <= 9; i++) {
            if (freq.get(i) != 9) {
                return false;
            }
        }
        return true;
    }
    /**
     * Constructs a SudokuBoard by reading data from a file.
     * Preconditions:
     *  - The board exists and is read properly
     *
     * Postconditions:
     *  - returns true if valid digits are inputted
     **/
    public boolean isValid() {
        for (int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {
                int val = board[row][col];
                if (val < 0 || val > 9) { 
                    return false; 
                }
            } 
        }
        return rowsValid() && colsValid() && squareValid();
    }
/**
 * Checks whether all rows in the Sudoku board contain unique non-zero numbers.
 *
 * Preconditions:
 *  - The 2D array 'board' must be non-null and have dimensions 9x9.
 *  - Each element in 'board' should be an integer between 0 and 9 inclusive.
 *  - (If called from isValid(), the range precheck is already guaranteed.)
 *
 * Postconditions:
 *  - Returns true if every row contains no duplicate digits among the numbers 1–9.
 *  - Returns false if any row contains a repeated number (1–9).
 *  - The board itself is not modified.
 */
    private boolean rowsValid() {
        for(int row = 0; row < 9; row++) {
            Set<Integer> viewed = new HashSet<>();
            for(int col = 0; col < 9; col++) {
                int val = board[row][col];
                if(val == 0) {
                    continue;
                }
                if (!viewed.add(val)){
                    return false;
                }
            }
        }
        return true;
    }

/**
 * Checks whether all columns in the Sudoku board contain unique non-zero numbers.
 *
 * Preconditions:
 *  - The 2D array 'board' must be non-null and have dimensions 9x9.
 *  - Each element in 'board' should be an integer between 0 and 9 inclusive.
 *  - (If called from isValid(), the range validity is already ensured.)
 *
 * Postconditions:
 *  - Returns true if every column contains no duplicate digits among 1–9.
 *  - Returns false if any column contains a repeated number (1–9).
 *  - The board itself is not modified.
 */
    private boolean colsValid() {
        for (int col = 0; col < 9; col++) {
            Set<Integer> viewed = new HashSet<>();
            for (int row = 0; row < 9; row++) { 
                int val=  board[row][col];
                if(val == 0) {
                    continue;
                }
                if(!viewed.add(val)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean squareValid() {
        for (int square = 1; square <= 9; square++) {
            int[][] mini = miniSquare(square);
            Set<Integer> viewed = new HashSet<>();
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    int val = mini[row][col];
                    if (val == 0) {
                        continue;
                    }
                    if(!viewed.add(val)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
/**
 * Checks whether all 3×3 subgrids in the Sudoku board contain unique non-zero numbers.
 *
 * Preconditions:
 *  - The 2D array 'board' must be non-null and have dimensions 9×9.
 *  - Each element in 'board' should be an integer between 0 and 9 inclusive.
 *  - (If called from isValid(), this range validity is already guaranteed.)
 *
 * Postconditions:
 *  - Returns true if every 3×3 subgrid contains no duplicate digits among 1–9.
 *  - Returns false if any subgrid contains a repeated number (1–9).
 *  - The Sudoku board itself is not modified.
 */
    private int[][] miniSquare(int spot) {
        int[][] mini = new int[3][3];
        for(int row = 0; row < 3; row++) {
            for(int col = 0; col < 3; col++) {
                mini[row][col] = board[(spot - 1) / 3 * 3 + row] [(spot - 1) % 3 * 3 + col];
            }
        }
        return mini;
    }
    /**
    * Method uses helper methods findEmpty(), and isSafe() to recursively solve the board.
    *
    * Preconditions:
    *  - The suduoku board is a 9x9 array
    *  - Each element in the array is a valid integer value 0-9
    *  - The initial board is valid according to sudoku rules.
    * Postconditions:
    *  - Returns true if the sudoku board contains the digits (0-9) in each row, column, 
        3x3 sub square without violating the rules.
    *  - Returns false if the boards initial or modified state violates any of the rules.
    */
    public boolean solve(){
        if (!isValid()) return false;
        if (isSolved()) return true;

        int[] empty = findEmptySpot();
        if(empty == null) return false;

        int row = empty[0];
        int col = empty[1];

        for(int num = 1; num <= 9; num++){
            if(isSafe(row, col, num)) {
                board[row][col] = num;
                if(solve()) return true;
                board[row][col] = 0;
            }
        }
        return false;
    }

    /**
    * Method checks the rows, columns, and subsquares as it's iterating to ensure the number being placed
    isn't equal to a number in that row,  column, or subsquare.
    *
    * Preconditions:
    *  - The suduoku board is a 9x9 array representing the current state
    *  - The number is between 1 and 9 inclusive.
    * Postconditions:
    *  - Returns true if the number is not in the same row, column, or subsquare.
    *  - Returns false if it does appear in any of those loactions.
    */
    private boolean isSafe (int row, int col, int num){
        for(int i = 0; i < 9; i++){
            if (board[row][i] == num){
                return false;
            }
            if (board[i][col] == num){
                return false;
            }
        }

        int r = (row / 3) * 3, c = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++){
                if (board[r + i][c + j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
    * Method finds an empty spot by scanning the rows and columns 
    *
    * Preconditions:
    *  - The suduoku board is a 9x9 array representing the current state 
    *  - 0 is considered an empty spot.
    * Postconditions:
    *  - Returns an array with 2 elements {row, col} providing the location of an empty spot
        on the board.
    *  - Returns null if the board is completely full
    */
    private int[] findEmptySpot() {
        for (int row = 0; row < 9; row++ ) {
            for(int col = 0; col < 9; col++) {
                if (board[row][col]  == 0) return new int[]{row,col};
            }
        }
        return null;
    }
    /**
     * The styling for the board is created 
     *
     * Postconditions:
     *  - layout of the sudoku board is created 
     **/
     
     @Override
     public String toString() {
         StringBuilder str = new StringBuilder();
         for (int row = 0; row < 9; row++) {
             if (row > 0 && row % 3 == 0) {
                 str.append("---+---+---\n");
             }
             for (int col = 0; col < 9; col++) {
                 if (col > 0 && col % 3 == 0) str.append("|");
                 int val = board[row][col];
                 str.append(val == 0 ? "*" : (char) ('0' + val));
             }
             str.append("\n");
         }
         return str.toString();
     }



}
/**
 * Output
 * 
 * Checking empty board...passed.
Checking incomplete, valid board...passed.
Checking complete, valid board...passed.
Checking dirty data board...passed.
Checking row violating board...passed.
Checking col violating board...passed.
Checking row&col violating board...passed.
Checking mini-square violating board...passed.
**** HORRAY: ALL TESTS PASSED ****
 */

 
 /*
  * Initial board
*34|678|912
*72|195|348
198|342|567
---+---+---
**9|*61|423
*26|853|791
*13|924|*56
---+---+---
*61|537|284
*8*|419|635
345|*86|179


Solving board...SOLVED in 0.001 seconds.

534|678|912
672|195|348
198|342|567
---+---+---
859|761|423
426|853|791
713|924|856
---+---+---
961|537|284
287|419|635
345|286|179
  */

