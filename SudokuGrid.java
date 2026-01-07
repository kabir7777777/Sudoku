/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sudoku;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Dillon
 */
public class SudokuGrid {
    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Sudoku Grid");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        // Create a JPanel with GridLayout
        JPanel gridPanel = new JPanel(new GridLayout(9, 9, 2, 2)); // 9x9 grid with 2px gaps

        // Array to hold the text fields
        JTextField[][] textFields = new JTextField[9][9];

        // Generate and add 81 text fields
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                JTextField textField = new JTextField();
                textField.setHorizontalAlignment(JTextField.CENTER); // Center-align text
                textField.setFont(new Font("Arial", Font.BOLD, 18)); // Set font size and style
                textFields[row][col] = textField; // Store in the array
                gridPanel.add(textField); // Add to the panel
            }
        }

        // Add the gridPanel to the frame
        frame.add(gridPanel, BorderLayout.CENTER);

        // Make the frame visible
        frame.setVisible(true);
    }
}
