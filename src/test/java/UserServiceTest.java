import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private UserService user=new UserService();

    @Test
   void T1_checkRegistrationAge(){
        assertEquals(true,user.checkRegistrationAge(18));
    }
    @Test
    void T2_checkRegistrationAge(){
        assertEquals(false,user.checkRegistrationAge(17));
    }
    @Test
    void T3_checkRegistrationAge(){
        assertEquals(true,user.checkRegistrationAge(-1));
    }

}