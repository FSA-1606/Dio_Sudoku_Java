import model.Board;
import view.SudokuFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();

        // Se o usuário NÃO passar argumentos, carrega o desafio real automaticamente
        if (args.length == 0) {
            System.out.println("Carregando desafio padrão interativo...");
            board.loadDefaultChallenge();
        } else {
            // Se passar argumentos (padrão DIO), processa a string antiga
            try {
                String[] cellsData = args[0].split(" ");
                for (String cell : cellsData) {
                    String[] parts = cell.split(";");
                    String[] coords = parts[0].split(",");
                    String[] state = parts[1].split(",");

                    int x = Integer.parseInt(coords[0]);
                    int y = Integer.parseInt(coords[1]);
                    int value = Integer.parseInt(state[0]);
                    boolean isFixed = Boolean.parseBoolean(state[1]);

                    board.initCell(x, y, value, isFixed);
                }
            } catch (Exception e) {
                System.out.println("Erro ao processar os argumentos. Iniciando jogo vazio.");
            }
        }

        // Abre a interface gráfica limpa
        SwingUtilities.invokeLater(() -> {
            SudokuFrame frame = new SudokuFrame(board);
            frame.setVisible(true);
        });
    }
}