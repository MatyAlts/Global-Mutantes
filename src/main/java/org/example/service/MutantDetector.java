package org.example.service;

import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class MutantDetector {

    private static final int SEQUENCE_LENGTH = 4;
    private static final int MIN_SEQUENCES_FOR_MUTANT = 2;
    private static final Set<Character> VALID_BASES = Set.of('A', 'T', 'C', 'G');

    public boolean isMutant(String[] dna) {
        if (!isValidDnaStructure(dna)) {
            return false;
        }

        final int n = dna.length;
        if (n < SEQUENCE_LENGTH) {
            return false;
        }
        final char[][] matrix = toCharMatrix(dna);
        int sequenceCount = 0;

        // Horizontal
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n - SEQUENCE_LENGTH; j++) {
                if (isSequence(matrix, i, j, 0, 1)) {
                    sequenceCount++;
                    if (sequenceCount >= MIN_SEQUENCES_FOR_MUTANT) {
                        return true;
                    }
                }
            }
        }

        // Vertical
        for (int i = 0; i <= n - SEQUENCE_LENGTH; i++) {
            for (int j = 0; j < n; j++) {
                if (isSequence(matrix, i, j, 1, 0)) {
                    sequenceCount++;
                    if (sequenceCount >= MIN_SEQUENCES_FOR_MUTANT) {
                        return true;
                    }
                }
            }
        }

        // Diagonal down-right
        for (int i = 0; i <= n - SEQUENCE_LENGTH; i++) {
            for (int j = 0; j <= n - SEQUENCE_LENGTH; j++) {
                if (isSequence(matrix, i, j, 1, 1)) {
                    sequenceCount++;
                    if (sequenceCount >= MIN_SEQUENCES_FOR_MUTANT) {
                        return true;
                    }
                }
            }
        }
        
        // Diagonal up-right
        for (int i = SEQUENCE_LENGTH - 1; i < n; i++) {
            for (int j = 0; j <= n - SEQUENCE_LENGTH; j++) {
                if (isSequence(matrix, i, j, -1, 1)) {
                    sequenceCount++;
                    if (sequenceCount >= MIN_SEQUENCES_FOR_MUTANT) {
                        return true;
                    }
                }
            }
        }

        return sequenceCount >= MIN_SEQUENCES_FOR_MUTANT;
    }

    private boolean isSequence(char[][] matrix, int row, int col, int rowDir, int colDir) {
        char base = matrix[row][col];
        for (int k = 1; k < SEQUENCE_LENGTH; k++) {
            if (matrix[row + k * rowDir][col + k * colDir] != base) {
                return false;
            }
        }

        // Enforce sequences of exactly four characters.
        if (hasSameChar(matrix, row - rowDir, col - colDir, base)) {
            return false;
        }
        int endRow = row + (SEQUENCE_LENGTH - 1) * rowDir;
        int endCol = col + (SEQUENCE_LENGTH - 1) * colDir;
        if (hasSameChar(matrix, endRow + rowDir, endCol + colDir, base)) {
            return false;
        }

        return true;
    }

    private boolean hasSameChar(char[][] matrix, int row, int col, char value) {
        return row >= 0 && row < matrix.length &&
                col >= 0 && col < matrix.length &&
                matrix[row][col] == value;
    }

    private boolean isValidDnaStructure(String[] dna) {
        if (dna == null || dna.length == 0) {
            return false;
        }
        final int n = dna.length;
        for (String row : dna) {
            if (row == null || row.length() != n) {
                return false;
            }
            for (char c : row.toCharArray()) {
                if (!VALID_BASES.contains(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    private char[][] toCharMatrix(String[] dna) {
        int n = dna.length;
        char[][] matrix = new char[n][n];
        for (int i = 0; i < n; i++) {
            matrix[i] = dna[i].toCharArray();
        }
        return matrix;
    }
}
