package com.mycompany.sudoku;

import java.util.Random;

public class SudokuGenerator extends SudokuSolver {
    public Random random = new Random();
    public int[][] generate(int cellsToRemove, int[][] copyGrid) {
        int[][] grid = new int[9][9];
        fillDiagonal(grid);
        solve(grid);
        for (int i = 0; i < 9; i++) {
            System.arraycopy(grid[i], 0, copyGrid[i], 0, 9);
        }
        removeCells(grid, cellsToRemove);
        for (int row = 0; row < copyGrid.length; row++) {
            for (int col = 0; col < copyGrid[row].length; col++) {
            System.out.print(copyGrid[row][col] + " ");
        }
        System.out.println(); 
    }
        return grid;  
    }

    public void fillDiagonal(int[][] grid) {
        for (int i = 0; i < 9; i += 3) {
            fillBox(grid, i, i);  
        }
    }

    public void fillBox(int[][] grid, int row, int col) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int num;
                do {
                    num = random.nextInt(9) + 1;
                } while (!isValid(grid, row + i, col + j, num));  
                grid[row + i][col + j] = num;
            }
        }
    }


    public void removeCells(int[][] grid, int count) {
        for (int i = 0; i < count; i++) {
            int row, col;
            do {
                row = random.nextInt(9);  
                col = random.nextInt(9);  
            } while (grid[row][col] == 0);  
            grid[row][col] = 0;  
        }
    }
}
