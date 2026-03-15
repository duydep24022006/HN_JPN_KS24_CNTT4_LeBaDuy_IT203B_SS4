import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Ex1Test {
    private Ex1 test= new Ex1();

    @Test
    void  TC01_isValidUsername(){
        String username = "user123";
        boolean result = test.isValidUsername(username);

        assertTrue(result);
    }
    @Test
    void  TC02_isValidUsername(){
        String username = "user";
        boolean result = test.isValidUsername(username);

        assertTrue(result);
    }

    @Test
    void  TC03_isValidUsername(){
        String username = "user 123";
        boolean result = test.isValidUsername(username);

        assertTrue(result);
    }



}