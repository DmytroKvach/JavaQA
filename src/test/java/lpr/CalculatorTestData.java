package lpr;

/** Each CSV row contains two operands followed by the expected result. */
final class CalculatorTestData {
    static final String ADDITION = """
            2, 3, 5
            -2, 2, 0
            0, -3, -3
            """;

    static final String SUBTRACTION = """
            7, 3, 4
            2, 5, -3
            -3, -3, 0
            """;

    static final String MULTIPLICATION = """
            4, 3, 12
            -4, -3, 12
            -4, 3, -12
            0, -5, 0
            """;

    static final String DIVISION = """
            12, 3, 4
            -7, 2, -3
            0, 3, 0
            """;

    private CalculatorTestData() {
    }
}
