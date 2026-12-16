package lpr;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.function.IntBinaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTaskTest {
    /** Defers the calculator call until JUnit checks it for an exception. */
    private record Calculation(IntBinaryOperator operation, int left, int right) implements Executable {
        @Override
        public void execute() {
            operation.applyAsInt(left, right);
        }
    }

    @DisplayName("Adds positive, negative and zero operands")
    @ParameterizedTest
    @CsvSource(textBlock = CalculatorTestData.ADDITION)
    void addReturnsExpectedResult(int left, int right, int expected) {
        assertEquals(expected, CalculatorTask.add(left, right));
    }

    @DisplayName("Adding one to the maximum int throws ArithmeticException")
    @Test
    void addRejectsOverflow() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::add, Integer.MAX_VALUE, 1));
    }

    @DisplayName("Adding minus one to the minimum int throws ArithmeticException")
    @Test
    void additionBelowMinimumIntegerThrows() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::add, Integer.MIN_VALUE, -1));
    }

    @DisplayName("Subtraction returns positive, negative and zero differences")
    @ParameterizedTest
    @CsvSource(textBlock = CalculatorTestData.SUBTRACTION)
    void subtractReturnsExpectedResult(int left, int right, int expected) {
        assertEquals(expected, CalculatorTask.subtract(left, right));
    }

    @DisplayName("Subtracting one from the minimum int throws ArithmeticException")
    @Test
    void subtractRejectsOverflow() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::subtract, Integer.MIN_VALUE, 1));
    }

    @DisplayName("Multiplication returns the signed product, including zero")
    @ParameterizedTest
    @CsvSource(textBlock = CalculatorTestData.MULTIPLICATION)
    void multiplyReturnsExpectedResult(int left, int right, int expected) {
        assertEquals(expected, CalculatorTask.multiply(left, right));
    }

    @DisplayName("Doubling the maximum int throws ArithmeticException")
    @Test
    void multiplyRejectsOverflow() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::multiply, Integer.MAX_VALUE, 2));
    }

    @DisplayName("Integer division returns the quotient rounded toward zero")
    @ParameterizedTest
    @CsvSource(textBlock = CalculatorTestData.DIVISION)
    void divideReturnsExpectedResult(int dividend, int divisor, int expected) {
        assertEquals(expected, CalculatorTask.divide(dividend, divisor));
    }

    @DisplayName("Dividing the minimum int by minus one throws ArithmeticException")
    @Test
    void divideRejectsOverflow() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::divide, Integer.MIN_VALUE, -1));
    }

    @DisplayName("Division by zero throws ArithmeticException")
    @Test
    void divisionByZeroThrows() {
        assertThrows(ArithmeticException.class, new Calculation(CalculatorTask::divide, 1, 0));
    }

    @DisplayName("Addition accepts a sum equal to the maximum int")
    @Test
    void additionCanReachLargestInteger() {
        assertEquals(Integer.MAX_VALUE, CalculatorTask.add(Integer.MAX_VALUE - 1, 1));
    }
}
