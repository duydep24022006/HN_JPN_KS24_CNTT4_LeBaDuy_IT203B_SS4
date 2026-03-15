import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserProcessorTest {
    private UserProcessor email;

    @BeforeEach
    void setUp(){
        email = new UserProcessor();
    }
    @Test
    void T01_processEmail(){
        String result=email.processEmail("user@gmail.com");
        assertEquals("user@gmail.com",result);
    }
    @Test
    void T02_processEmail(){
        String result=email.processEmail("usergmail.com");
        assertEquals("user@gmail.com",result);
    }
    @Test
    void T03_processEmail(){
        String result=email.processEmail("user@gmail");
        assertEquals("user@gmail.com",result);
    }
    @Test
    void T04_processEmail(){
        String result=email.processEmail("Example@gmail.com");
        assertEquals("example@gmail.com",result);
    }

}