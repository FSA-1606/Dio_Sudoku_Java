package view;

import model.Board;

public class BoardView {
    public void display(Board board) {
        System.out.println("\n === SUDOKU ===");
        System.out.println("    0 1 2   3 4 5   6 7 8  (Colunas)");
        System.out.println("  +-------+-------+-------+");
        for (int row = 0; row < 9; row++) {
            if (row > 0 && row % 3 == 0) {
                System.out.println("  +-------+-------+-------+");
            }
            System.out.print(row + " | ");
            for (int col = 0; col < 9; col++) {
                if (col > 0 && col % 3 == 0) {
                    System.out.print("| ");
                }
                int val = board.getValue(col, row);
                if (val == 0) {
                    System.out.print(". ");
                } else {
                    // Destaca visualmente os números fixos iniciais
                    if (board.isFixed(col, row)) {
                        System.out.print(val + "* ");
                    } else {
                        System.out.print(val + " ");
                    }
                }
            }
            System.out.println("|");
        }
        System.out.println("  +-------+-------+-------+");
        System.out.println("Nota: Numeros com * sao fixos do desafio.\n");
    }
}