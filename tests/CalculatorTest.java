import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private double calculate(double first, char op, double second) {
        Calculator calculator = new Calculator();
        calculator.setCurrentResult(first);
        calculator.setOperator(op);
        return calculator.calculate(second);
    }

    @Test
    void addsNumbers() {
        assertEquals(5.0, calculate(2, '+', 3));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(-1.0, calculate(2, '-', 3));
    }

    @Test
    void multipliesDecimals() {
        assertEquals(50.0, calculate(12.5, '*', 4));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.5, calculate(10, '/', 4));
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculate(8, '/', 0));
    }

    @Test
    void rejectsUnsupportedOperator() {
        assertThrows(IllegalArgumentException.class, () -> calculate(8, '%', 2));
    }

    @Test
    void parsesDecimalOperand() {
        assertEquals(-12.5, Console.parseOperand("-12.5"));
    }

    @Test
    void rejectsInvalidOperand() {
        assertThrows(IllegalArgumentException.class, () -> Console.parseOperand("abc"));
    }

    @Test
    void trimsOperatorInput() {
        assertEquals('*', Console.getOperator(" * "));
    }

    @Test
    void rejectsInvalidOperatorInput() {
        assertThrows(IllegalArgumentException.class, () -> Console.getOperator("++"));
    }
}
