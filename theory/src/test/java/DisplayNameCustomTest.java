import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Понятное имя для теста")
public class DisplayNameCustomTest {

    /** задаем имя тесту*/
    @Test
    @DisplayName("Проверка входных данных")
    void inputData() {
    }

    @DisplayName("Проверка критических ситуаций")
    @Test
    void criticalCases() {
    }
}
