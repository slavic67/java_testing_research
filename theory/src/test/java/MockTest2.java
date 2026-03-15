import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class MockTest2 {

    @Mock
    List<String> mockList;

    @Test
    public void whenMockAnnotation () {
        //создаем правило: вернуть 10 при вызове метода size
        Mockito.doReturn(10).when(mockList).size();

        //тут вызывается метод и вернет 10!!
        assertEquals(10, mockList.size());
    }

    @Test
    public void whenMockAnnotationV2() {
        //создаем правило: вернуть 10 при вызове метода size
        Mockito.when(mockList.size() ).thenReturn(10);

        //тут вызывается метод и вернет 10!!
        assertEquals(10, mockList.size());
    }

    @Test
    public void whenMockAnnotationThrow() {
        Mockito.when(mockList.size() ).thenThrow(IllegalStateException.class);
//        Mockito.doThrow(IllegalStateException.class).when(mockList).size(); 2-ой вариант
        mockList.size(); //тут кинется исключение
    }

    @Test
    public void whenMockAnnotation3() {
        /** Метод 	Тип параметра
         1 	any() -	Object, включая null
         2 	any(ClassName.class) -	ClassName
         3 	anyInt() -	int
         4 	anyBoolean() -	boolean
         5 	anyDouble() -	double
         6 	anyList() -	List*/
        //добавление первого правила
        Mockito.doReturn("Иван").when(mockList).get(10);
        //добавление второго правила
        Mockito.doReturn("Марья").when(mockList).get(500);

        assertEquals("Иван", mockList.get(10));
        assertEquals("Марья", mockList.get(500));

    }

    @Test
    public void whenMockAnnotation4() {

        /** doAnswer - позволяет переопределить вызываемый метод*/
        Mockito.doAnswer(invocation -> {
            int parameter = invocation.getArgument(0);
            return parameter * parameter;
        }).when(mockList).get(anyInt());

        assertEquals(100, mockList.get(10));
        assertEquals(25, mockList.get(5));
    }

    /** mock-static - позволяет задать поведение static классам и методам*/
//    @Test
//    void givenStaticMethodWithNoArgs () {
//
//        try (MockedStatic< StaticUtils> utilities =  Mockito.mockStatic( StaticUtils.class)) {
//            //добавляем правило
//            utilities.when(StaticUtils::name).thenReturn("Привет");
//
//            //проверяем, что правило работает
//            assertEquals("Привет", StaticUtils.name());
//        }
//    }

    @Test
    public void whenMockAnnotation5() {
        //вызов метода
        String name = mockList.get(10);

        //проверяем вызывался ли метод
        Mockito.verify(mockList).get(10);
    }

    @Test
    public void whenMockAnnotation6() {
        String name1 = mockList.get(1);  //вызов метода
        String name2 = mockList.get(2);  //вызов метода
        String name3 = mockList.get(3);  //вызов метода

        /**
         *  	Метод 	Описание
         * 1 	never() - Метод никогда не должен вызываться
         * 2 	times(n) -	n раз
         * 3 	atLeast(n) - 	n или больше раз
         * 4 	atLeastOnce() -	1 или больше раз
         * 5 	atMost(n) -	n или меньше раз
         * 6 	only()  -	Должен быть только один вызов и только к этому методу
         * */

        //проверяем, что метод get() вызывался 3 раза
        Mockito.verify(mockList, times(3)).get(anyInt());
    }

    @Test
    public void whenMockAnnotation7() {
        List<String> mockedList = mock(ArrayList.class);
        mockedList.size();
        mockedList.add("a parameter");
        mockedList.clear();

        //Проверяем очередность выплонения методов
        InOrder inOrder = Mockito.inOrder(mockedList);
        inOrder.verify(mockedList).size();
        inOrder.verify(mockedList).add("a parameter");
        inOrder.verify(mockedList).clear();
    }

    @Test
    public void whenMockAnnotation8() {
        //задаем поведение метода (нужно только для демонстрации)
        Mockito.when(mockList.size()).thenThrow(IllegalStateException.class);

        //проверяем бросится ли IllegalStateException при вызове метода size
        assertThrows(IllegalStateException.class, () -> mockList.size());
    }
}
