import org.junit.jupiter.api.Test;

import java.net.CacheRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    @Test
    public void add() {
        Calculator calc = new Calculator();
        int result = calc.add(2,3);
        /** assertEquals(): он сравнивает переданные ему параметры, о чем говорит слово equals в его названии.
         Если параметры, переданные в assertEquals(), неравны, то метод кинет исключение и тест будет считаться проваленным.
         Это исключение не помешает выполнению остальных тестов.*/
        assertEquals(5, result);
    }
    @Test
    public void sub() {
        Calculator calc = new Calculator();
        int result = calc.sub(10,10);
        assertEquals(0, result);
    }
    @Test
    public void mul() {
        Calculator calc = new Calculator();
        int result = calc.mul(-5,-3);
        assertEquals(15, result);
    }
    @Test
    public void div() {
        Calculator calc = new Calculator();
        int result= calc.div(5,3);
        assertEquals(0, result);
    }
}
