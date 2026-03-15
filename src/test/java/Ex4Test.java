import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ex4Test {
    Ex4 service = new Ex4();

    @Test
    void testEvaluatePasswordStrength(){
        assertAll(

                () -> assertEquals("Mạnh",
                        service.evaluatePasswordStrength("Abc123!@")),

                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("abc123!@")),

                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("ABC123!@")),

                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("Abcdef!@")),

                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("Abc12345")),

                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("Ab1!")),

                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("password")),

                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("ABC12345"))
        );
    }

}