package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ScoreClassifierStatementTest {
    @Test
    void rejectsNullScores() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(null));
    }

    @Test
    void rejectsEmptyScores() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(new int[0]));
    }

    @Test
    void rejectsScoreBelowZero() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(new int[]{-1}));
    }

    @Test
    void rejectsScoreAboveTen() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(new int[]{11}));
    }

    @Test
    void returnsExcellentForHighAverage() {
        assertEquals("Gioi", ScoreClassifier.classify(new int[]{8, 9}));
    }

    @Test
    void returnsGoodForAverageAtLeastSixPointFive() {
        assertEquals("Kha", ScoreClassifier.classify(new int[]{6, 7}));
    }

    @Test
    void returnsAverageForAverageAtLeastFive() {
        assertEquals("Trung binh", ScoreClassifier.classify(new int[]{5, 6}));
    }

    @Test
    void returnsWeakForLowAverage() {
        assertEquals("Yeu", ScoreClassifier.classify(new int[]{0, 4}));
    }
}