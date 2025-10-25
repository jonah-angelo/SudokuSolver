// Jonah Angelo
// CS 143
// HW #1: Sudoku #1
// This program will set up the sudoku board layout

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SudokuBoard {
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
     
    public SudokuBoard(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(filePath));

        if (lines.size() != 9) {
            throw new IllegalArgumentException("File must contain 9 non-empty lines");
        }

        for (int row = 0; row < 9; row++) { 
            String line = lines.get(row).replaceAll("\\s+", "");
            // if(line.length() != 9) {
            //     throw new IllegalArgumentException("")
            // }
            for (int col = 0; col < 9; col++) {
                char c = line.charAt(col);
                int v= 0;
                if (c == '.' || c == '*' || c == '0') {
                    v = 0;
                } else if (c >= '1' && c <= '9') {
                    v = c - '0';
                }
                board[row][col] = v;
            }
        }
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
         for (int i = 0; i < 9; i++) {
             if (i > 0 && i % 3 == 0) {
                 str.append("---+---+---\n");
             }
             for (int j = 0; j < 9; j++) {
                 if (j > 0 && j % 3 == 0) str.append("|");
                 int val = board[i][j];
                 str.append(val == 0 ? "*" : (char) ('0' + val));
             }
             str.append("\n");
         }
         return str.toString();
     }



}
