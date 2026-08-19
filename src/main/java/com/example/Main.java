package com.example;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        int[] scores = {8, 7, 9};
        System.out.println("Xep loai: " + ScoreClassifier.classify(scores));
    }
}