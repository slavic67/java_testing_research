import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest2 {
    private Calculator calc = new Calculator();

    @BeforeAll
    public static void init(){
        /** @BeforeAll - метод, который будет вызван один раз перед всеми тестовыми методами.
         * так же существует парная аннотация @AfterAll. Метод, помеченный ею,
         * JUnit вызовет после всех тестовых методов.*/
        System.out.println("BeforeAll init() method called");
    }

    @BeforeEach
    public void initEach(){
        System.out.println("BeforeEach initEach() method called");
    }

    @Test
    public void add(){
        System.out.println("Testing Addition");
    }

    @Test
    public void sub() {
        System.out.println("Testing Subtraction");
    }

    @Test
    public void mul(){
        System.out.println("Testing Multiplication");
    }

    @Test
    public void div() {
        System.out.println("Testing Division");
    }
}
