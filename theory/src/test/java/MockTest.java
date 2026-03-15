import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

/**с помощью @ExtendWith  подключаем Mockito  */
@ExtendWith(MockitoExtension.class)
public class MockTest {

    /** @Mock создает виртуальный моковый объект*/
    @Mock
    List mockList2;

    /** @Spy - борачивает клас и позволяет пользоваться существующими методами*/
    @Spy
    List mockList = new ArrayList<String>();

    @Test
    public void whenNotUseMockAnnotation_thenCorrect() {
        //  создаем фейковый объект типа ArrayList
        List mockList = Mockito.mock(ArrayList.class);
        //эти методы не будут ничего делать – это заглушки
        mockList.add("one");
        mockList.add("two");
    }

    @Test
    public void whenMockAnnotation() {
        /** spy - оборачивает клас и позволяет пользоваться существующими методами,
         * также может перехватывать бращение ко всем методам и переменным таких объектов*/
        List<String> mockList = Mockito.spy(new ArrayList<String>());
        //эти методы будут работать!  mockList.add("one");  mockList.add("two"); }
        }
}
