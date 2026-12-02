import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloWorldTest {

    private final HelloWorld hello = new HelloWorld();

    // Test 1: Checks that the greeting is correct.
    @Test
    void testHelloWorldMessage() {
        assertEquals("Hello, World!", hello.getMessage());
    }

    // Test 2: Checks that the message is not empty.
    @Test
    void testMessageIsNotEmpty() {
        assertFalse(hello.getMessage().isEmpty());
    }

    // Test 3: Checks that the message is returned consistently.
    @Test
    void testMessageIsConsistent() {
        assertEquals(hello.getMessage(), hello.getMessage());
    }
}