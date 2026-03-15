import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import static java.time.Duration.ofSeconds;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    /**@Disabled - позволяет выключить определенный тест, чтобы JUnit его не вызывал. */
    @Disabled("Тест временно отключен. Правда, правда")
    @Test
    void testOnDev(){
        System.setProperty("ENV", "DEV");
        Assumptions.assumeFalse("DEV".equals(System.getProperty("ENV")));
    }

    @Test
    void testOnProd(){
        System.setProperty("ENV", "PROD");
        Assumptions.assumeFalse("DEV".equals(System.getProperty("ENV")));
    }

    @Nested
    public class DevStagingEnvironment {
        @Test
        void testOnDev(){
            System.setProperty("ENV", "DEV");
            Assumptions.assumeFalse("DEV".equals(System.getProperty("ENV")));
        }
    }

    /**@Nested - позволяет вызывать тестовые методы у вложенных классов */
    @Nested
    public class ProductionEnvironment {
        @Test
        void testOnProd(){
            System.setProperty("ENV", "PROD");
            Assumptions.assumeFalse("DEV".equals(System.getProperty("ENV")));
        }
    }

    /**@ExtendWith - позволяет создавать фековые классы для эмуляции работы*/
//    @Test
//    @ExtendWith(WebServerExtension.class)
//    void getProductList(@WebServerUrl String serverUrl) {
//        WebClient webClient = new WebClient();
//        // Use WebClient to connect to web server using serverUrl and verify response
//        assertEquals(200, webClient.get(serverUrl + "/products").getResponseStatus());
//    }

    /** позволяет задать время на выполнение теста.
     * Если выполнение теста заняло больше времени, чем указанно в аннотации, то он считается проваленным.*/
    @Test
    @Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
    void failsIfExecutionTimeExceeds100Milliseconds() {
        // тест упадет, если займет более 100 миллисекунд
    }

    /** @ParameterizedTest - метод будет вызываться n-раз
     * и каждый раз будет передаваться очередное значение*/
    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3 })
    void testMethod(int argument) {
        System.out.println("argument: " + argument);
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3 })
    void testMethodWithAutoboxing(Integer argument) {
        //test code
    }

    /** @NullSource - позволяет передать null в качестве аргумента*/
    @ParameterizedTest
    @NullSource
    void testMethodNullSource(Integer argument) {
        assertTrue(argument == null);
    }

    enum Direction {
        EAST, WEST, NORTH, SOUTH
    }

    /** @EnumSource - передает в метод все значения определенного Enum’а*/
    @ParameterizedTest
    @EnumSource(Direction.class)
    void testWithEnumSource(Direction d) {
        assertNotNull(d);
    }

    static Stream<String> argsProviderFactory() {
        return Stream.of("один", "два",  "три");
    }

    /**@MethodSource - итерируется по объекту и поочередно передает значения в качестве аргумента функции */
    @ParameterizedTest
    @MethodSource("argsProviderFactory")
    void testWithMethodSource(String argument) {
        assertNotNull(argument);
    }

    /** @CsvSouce -  позволяет перечислить значения параметров метода просто через запятую.*/
    @ParameterizedTest
    @CsvSource({
            "alex, 30, Программист, Работает",
            "brian, 35, Тестировщик, Работает",
            "charles, 40, Менеджер, Пинает"
    })
    void testWithCsvSource(String name, int age, String occupation, String status) {
        //код метода
    }

    @Test
    public void whenAssertingEquality () {
        String expected = "3.1415";
        String actual = "3";

        /**
         * assertEquals 	Проверяет, что два объекта равны
         * assertArrayEquals 	Проверяет, что два массива содержат равные значения
         * assertNotNull 	Проверяет, что аргумент не равен null
         * assertNull 	Проверяет, что аргумент равен null
         * assertNotSame 	Проверят, что два аргумента — это не один и тот же объект
         * assertSame 	Проверят, что два аргумента — это один и тот же объект
         * assertTrue 	Проверяет, что аргумент равен true
         * assertFalse 	Проверяет, что аргумент равен false
         * */
        assertEquals(expected, actual);
    }

    @Test
    public void whenAssertingArraysEquality() {
        char[] expected = {'J','u','n','i','t'};
        char[] actual = "Junit".toCharArray();

        assertArrayEquals(expected, actual);
    }

    /** assertAll - выполняет все проверки, даже если один из assert упадет */
//    @Test
//    public void AssertingAllFields() {
//        Address address = unitUnderTest.methodUnderTest();
//        assertAll("Сложный сценарий сравнение адреса",
//                () -> assertEquals("Вашингтон", address.getCity()),
//                () -> assertEquals("Oracle Parkway", address.getStreet()),
//                () -> assertEquals("500", address.getNumber())
//        );
//    }

    @Test
    public void whenAssertingTimeout() {
        /** assertTimeout - задает ограничения на время выполнения метода*/
        assertTimeout(
                ofSeconds(2),
                () -> {
                    // пауза в одну секунду
                    Thread.sleep(1000);
                }
        );
    }

    @Test
    void whenAssertingException() {
        /** assertThrows - проверяет, чтобы указанный код выкинул нужное исключение*/
        Throwable exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    throw new IllegalArgumentException("Exception message");
                }
        );
        assertEquals("Exception message", exception.getMessage());
    }
}
