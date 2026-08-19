package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ScoreClassifierPathTest {
    @Test
    void followsSingleIterationPath() {
        assertEquals("Gioi", ScoreClassifier.classify(new int[]{8}));
    }

    @Test
    void followsMultipleIterationPath() {
        assertEquals("Kha", ScoreClassifier.classify(new int[]{6, 7, 7}));
    }

    @Test
    void rejectsInvalidFirstElementPath() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(new int[]{-1, 8}));
    }

    @Test
    void rejectsInvalidLaterElementPath() {
        assertThrows(IllegalArgumentException.class, () -> ScoreClassifier.classify(new int[]{8, 11}));
    }

    @Test
    void followsExcellentBoundaryPath() {
        assertEquals("Gioi", ScoreClassifier.classify(new int[]{8, 8}));
    }

    @Test
    void followsGoodBoundaryPath() {
        assertEquals("Kha", ScoreClassifier.classify(new int[]{6, 7}));
    }

    @Test
    void followsAverageBoundaryPath() {
        assertEquals("Trung binh", ScoreClassifier.classify(new int[]{4, 6}));
    }

    @Test
    void followsWeakPath() {
        assertEquals("Yeu", ScoreClassifier.classify(new int[]{0, 0}));
    }
}