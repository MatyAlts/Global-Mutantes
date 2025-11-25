package org.example.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MutantDetectorTest {

    private final MutantDetector detector = new MutantDetector();

    @Test
    @DisplayName("Should return true for mutant with horizontal and vertical sequences")
    void isMutant_HorizontalAndVertical_ReturnsTrue() {
        String[] dna = {"ATGCGA", "CAGTGC", "TTATGT", "AGAAGG", "CCCCTA", "TCACTG"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for mutant with two vertical sequences")
    void isMutant_TwoVertical_ReturnsTrue() {
        String[] dna = {"ATGCGA", "AAGTGC", "ATATGT", "AGAAGG", "ACCCTA", "TCACTG"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for mutant with diagonal sequences")
    void isMutant_Diagonal_ReturnsTrue() {
        String[] dna = {"ATGCGA", "CAGTGC", "TTATGT", "AGAATG", "CCCCTA", "TCACTG"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for human with only one sequence")
    void isMutant_OneSequence_ReturnsFalse() {
        String[] dna = {"ATGCGA", "CAGTGC", "TTATTT", "AGACGG", "GCGTCA", "TCACTG"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for human with no sequences")
    void isMutant_NoSequences_ReturnsFalse() {
        String[] dna = {"ATGCGA", "CAGTGC", "TTATGC", "AGACGG", "GCGTCA", "TCACTG"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for small DNA 3x3")
    void isMutant_SmallDna_ReturnsFalse() {
        String[] dna = {"ATG", "CAG", "TTA"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for non-square matrix")
    void isMutant_NonSquareMatrix_ReturnsFalse() {
        String[] dna = {"ATGC", "CAGT", "TTAT", "AGA"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for DNA with invalid characters")
    void isMutant_InvalidCharacters_ReturnsFalse() {
        String[] dna = {"ATGCGA", "CAGTGC", "TTATGT", "AGAXGG", "CCCCTA", "TCACTG"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for mutant with multiple horizontal sequences")
    void isMutant_MultipleHorizontal_ReturnsTrue() {
        String[] dna = {"AAAAGA", "CAGTGC", "TTATGT", "AGAAGG", "CCCCTA", "TCACTG"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for mutant with both diagonals")
    void isMutant_BothDiagonals_ReturnsTrue() {
        String[] dna = {"AGGCGA", "CATTGC", "TTATGT", "AGAAGG", "CCCCTA", "TCACTG"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for large DNA")
    void isMutant_LargeDna_ReturnsTrue() {
        String[] dna = {
            "ATGCGAATGC",
            "CAGTGCATGC",
            "TTATGTATGC",
            "AGAAGGATGC",
            "CCCCTAATGC",
            "TCACTGATGC",
            "ATGCGAATGC",
            "CAGTGCATGC",
            "TTATGTATGC",
            "AGAAGGATGC"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for all same character")
    void isMutant_AllSameCharacter_ReturnsTrue() {
        String[] dna = {"AAAA", "AAAA", "AAAA", "AAAA"};
        assertTrue(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for only one sequence found")
    void isMutant_OnlyOneSequence_ReturnsFalse() {
        String[] dna = {"AAAAT", "CAGTG", "TTATG", "AGACG", "GCGTA"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return false for null DNA")
    void isMutant_NullDna_ReturnsFalse() {
        assertFalse(detector.isMutant(null));
    }

    @Test
    @DisplayName("Should return false for empty DNA")
    void isMutant_EmptyDna_ReturnsFalse() {
        assertFalse(detector.isMutant(new String[]{}));
    }

    @Test
    @DisplayName("Should return false for sequence longer than four")
    void isMutant_LongerThanFour_ReturnsFalse() {
        String[] dna = {"AAAAA", "CAGTG", "TTATG", "AGACG", "GCGTG"};
        assertFalse(detector.isMutant(dna));
    }

    @Test
    @DisplayName("Should return true for diagonal in corner")
    void isMutant_DiagonalInCorner_ReturnsTrue() {
        String[] dna = {"AAAA", "ACCC", "ACCC", "ACCC"};
        assertTrue(detector.isMutant(dna));
    }
}
