package ru.sfu.testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlowchartCalculatorTest {
    private FlowchartCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new FlowchartCalculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @ParameterizedTest(name = "{0}: a={1}, b={2}, x={3} -> {4}")
    @CsvSource({
            "TC-FC-01, 2, 0, 2.0, 2.0",
            "TC-FC-02, 3, 0, 6.0, 3.0",
            "TC-FC-03, 3, 1, 1.0, 1.0",
            "TC-FC-04, 1, 0, 2.0, 3.0"
    })
    void calculatesAccordingToFlowchart(String id, int a, int b, double x, double expected) {
        calculator.calculate(a, b, x);
        assertEquals(expected, calculator.result(), 0.0, id);
    }

    @Test
    void resultIsAbsentBeforeCalculation() {
        assertNull(calculator.result());
    }

    @Test
    void storesFractionalResultAndReturnsSameCalculator() {
        FlowchartCalculator returned = calculator.calculate(3, 0, 1.0);

        assertSame(calculator, returned);
        Double result = assertInstanceOf(Double.class, calculator.result());
        assertTrue(result > 0.0 && result < 1.0);
        assertEquals(1.0 / 3.0, result, 1e-12);
    }

    @Test
    void rejectsNonFiniteInputWithoutChangingPreviousResult() {
        calculator.calculate(3, 1, 1.0);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(2, 0, Double.NaN));
        assertEquals(1.0, calculator.result(), 0.0);
    }
}
