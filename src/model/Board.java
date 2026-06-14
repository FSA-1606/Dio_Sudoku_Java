package model;

public class Board {
    private final int[][] matrix = new int[9][9];
    private final boolean[][] fixed = new boolean[9][9];

    // Inicializa o tabuleiro com base nos argumentos passados
    public void initCell(int x, int y, int value, boolean isFixed) {
        if (x >= 0 && x < 9 && y >= 0 && y < 9) {
            matrix[y][x] = value;
            fixed[y][x] = isFixed;
        }
    }

    // Carrega um tabuleiro completo e interativo caso nenhum argumento seja fornecido
    public void loadDefaultChallenge() {
        int[][] defaultGrid = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        // Alimenta o tabuleiro marcando os números existentes como fixos (true)
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (defaultGrid[row][col] != 0) {
                    this.initCell(col, row, defaultGrid[row][col], true);
                } else {
                    this.initCell(col, row, 0, false);
                }
            }
        }
    }

    public boolean changeValue(int x, int y, int value) {
        if (fixed[y][x]) {
            System.out.println("Erro: Esta celula faz parte do desafio inicial e nao pode ser alterada.");
            return false;
        }
        if (value < 0 || value > 9) {
            System.out.println("Erro: O valor deve ser entre 1 e 9 (ou 0 para limpar).");
            return false;
        }
        matrix[y][x] = value;
        return true;
    }

    public int getValue(int x, int y) {
        return matrix[y][x];
    }

    public boolean isFixed(int x, int y) {
        return fixed[y][x];
    }

    // Verifica se o jogo foi concluído com sucesso
    public boolean hasWon() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (matrix[i][j] == 0 || !isValidPlacement(j, i, matrix[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValidPlacement(int x, int y, int val) {
        // Valida linha e coluna simulaneamente
        for (int i = 0; i < 9; i++) {
            if (i != x && matrix[y][i] == val) return false;
            if (i != y && matrix[i][x] == val) return false;
        }
        // Valida o quadrante 3x3
        int boxRowStart = (y / 3) * 3;
        int boxColStart = (x / 3) * 3;
        for (int r = boxRowStart; r < boxRowStart + 3; r++) {
            for (int c = boxColStart; c < boxColStart + 3; c++) {
                if ((r != y || c != x) && matrix[r][c] == val) return false;
            }
        }
        return true;
    }
}