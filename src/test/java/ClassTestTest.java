import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClassTestTest {
    private ClassTest test = new ClassTest();

    @Test
    void cong() {
        assertEquals(2,test.cong(1,1));
    }
}