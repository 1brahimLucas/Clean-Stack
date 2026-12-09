package com.cleanstack.service;

public final class ScoreCalculator {

    private ScoreCalculator() {}

    public static int calculate(int impact, int risk, int effort) {
        double weighted = impact * 0.4 + risk * 0.4 + (6 - effort) * 0.2;
        return (int) Math.round(weighted / 5 * 100);
    }
}