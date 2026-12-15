package lpr;

/** Provides checked arithmetic for signed integers. */
public final class CalculatorTask {
    /** All calculator operations are static. */
    private CalculatorTask() {
    }

    /**
     * Adds two integers.
     *
     * @return the sum
     * @throws ArithmeticException if the sum is outside the int range
     */
    public static int add(int left, int right) {
        return Math.addExact(left, right);
    }

    /**
     * Subtracts the right operand from the left operand.
     *
     * @return the difference
     * @throws ArithmeticException if the difference is outside the int range
     */
    public static int subtract(int left, int right) {
        return Math.subtractExact(left, right);
    }

    /**
     * Multiplies two integers.
     *
     * @return the product
     * @throws ArithmeticException if the product is outside the int range
     */
    public static int multiply(int left, int right) {
        return Math.multiplyExact(left, right);
    }

    /**
     * Divides two integers, rounding toward zero.
     *
     * @return the quotient
     * @throws ArithmeticException if the divisor is zero or the quotient is outside the int range
     */
    public static int divide(int dividend, int divisor) {
        return Math.divideExact(dividend, divisor);
    }
}
