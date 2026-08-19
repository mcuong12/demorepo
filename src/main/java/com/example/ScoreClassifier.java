package com.example;

public final class ScoreClassifier {
    private ScoreClassifier() {
    }

    public static String classify(int[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Scores must not be empty");
        }

        int total = 0;
        for (int score : scores) {
            if (score < 0 || score > 10) {
                throw new IllegalArgumentException("Each score must be from 0 to 10");
            }
            total += score;
        }

        double average = (double) total / scores.length;
        if (average >= 8) {
            return "Gioi";
        }
        if (average >= 6.5) {
            return "Kha";
        }
        if (average >= 5) {
            return "Trung binh";
        }
        return "Yeu";
    }
}