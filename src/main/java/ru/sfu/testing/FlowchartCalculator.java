package ru.sfu.testing;

public final class FlowchartCalculator {
    private Double result;

    public FlowchartCalculator calculate(int a, int b, double x) {
        if (!Double.isFinite(x)) {
            throw new IllegalArgumentException("x must be finite");
        }

        result = evaluate(a, b, x);
        return this;
    }

    public Double result() {
        return result;
    }

    private static double evaluate(int a, int b, double x) {
        if (a > 1 && b == 0) {
            x = x / a;
        }
        if (a == 2 || x > 1) {
            x = x + 1;
        }
        return x;
    }
}
