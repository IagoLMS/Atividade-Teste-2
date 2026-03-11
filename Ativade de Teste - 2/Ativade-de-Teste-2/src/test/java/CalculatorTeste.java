import static org.junit.jupiter.api.Assertions.*;

import com.example.Calculator;
import org.junit.jupiter.api.Test;

public class CalculatorTeste {

    Calculator calc = new Calculator();

    @Test
    void testSomaPositivos() {
        assertEquals(5, calc.sum(2,3));
    }

    @Test
    void testSomaNegativo() {
        assertEquals(3, calc.sum(5,-2));
    }

    @Test
    void testSubtracao() {
        assertEquals(4, calc.subtract(7,3));
    }

    @Test
    void testMultiplicacao() {
        assertEquals(12, calc.multiply(4,3));
    }

    @Test
    void testDivisao() {
        assertEquals(5, calc.divide(10,2));
    }

    @Test
    void testDivisaoPorZero() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(10,0);
        });
    }
}