import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    AuthService auth = new AuthService();

    @Test
    void loginValido(){
        assertTrue(auth.login("admin","123"));
    }

    @Test
    void loginInvalido(){
        assertFalse(auth.login("admin","456"));
    }

    @Test
    void usuarioVazio(){
        assertFalse(auth.login("", "123"));
    }

    @Test
    void senhaVazia(){
        assertFalse(auth.login("admin", ""));
    }
}