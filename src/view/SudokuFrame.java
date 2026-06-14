package view;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import model.Board;

public class SudokuFrame extends JFrame {
    private final Board board;
    private final JTextField[][] fields = new JTextField[9][9];

    public SudokuFrame(Board board) {
        this.board = board;
        
        setTitle("DIO - Java Sudoku");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null); 
        
        // Grid 9x9 com espaçamento de 2 pixels para simular as linhas
        setLayout(new GridLayout(9, 9, 2, 2));
        getContentPane().setBackground(Color.DARK_GRAY); // Fundo escuro realça a grade
        
        initComponent();
    }

    private void initComponent() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                fields[row][col] = new JTextField();
                JTextField field = fields[row][col];
                
                field.setHorizontalAlignment(JTextField.CENTER);
                field.setFont(new Font("Arial", Font.BOLD, 20));
                
                int val = board.getValue(col, row);
                
                if (val != 0) {
                    field.setText(String.valueOf(val));
                    
                    if (board.isFixed(col, row)) {
                        field.setEditable(false);
                        field.setBackground(new Color(220, 220, 220)); 
                        field.setForeground(Color.BLACK);
                    }
                }

                // Se a célula NÃO for fixa, adiciona o escutador de digitação
                if (!board.isFixed(col, row)) {
                    final int currentRow = row;
                    final int currentCol = col;
                    
                    field.getDocument().addDocumentListener(new DocumentListener() {
                        @Override
                        public void insertUpdate(DocumentEvent e) {
                            processChange(currentCol, currentRow, field.getText());
                        }

                        @Override
                        public void removeUpdate(DocumentEvent e) {
                            processChange(currentCol, currentRow, field.getText());
                        }

                        @Override
                        public void changedUpdate(DocumentEvent e) {
                            processChange(currentCol, currentRow, field.getText());
                        }
                    });
                }
                
                add(field);
            }
        }
    }

    // Processa a digitação do usuário em tempo real
    private void processChange(int x, int y, String text) {
        // Se o usuário apagou o campo, define como 0 no tabuleiro
        if (text.trim().isEmpty()) {
            board.changeValue(x, y, 0);
            return;
        }

        try {
            int value = Integer.parseInt(text.trim());
            
            // Valida se o número está no intervalo correto do Sudoku
            if (value >= 1 && value <= 9) {
                board.changeValue(x, y, value);
                
                // Verifica a cada dígito se o jogador completou o desafio
                if (board.hasWon()) {
                    // Executa a mensagem de vitória de forma limpa na interface
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Parabéns! Você resolveu o Sudoku com sucesso! 🏆", 
                            "Vitória!", 
                            JOptionPane.INFORMATION_MESSAGE);
                    });
                }
            } else {
                // Limpa o campo se digitarem algo inválido (ex: 0 ou 99)
                SwingUtilities.invokeLater(() -> fields[y][x].setText(""));
            }
        } catch (NumberFormatException e) {
            // Se digitarem letras, limpa o campo automaticamente
            SwingUtilities.invokeLater(() -> fields[y][x].setText(""));
        }
    }
}