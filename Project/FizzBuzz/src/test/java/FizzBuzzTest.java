import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {
    
    // Test Fizz if input = 3
    @Test
    void shouldReturnFizzWhenNumberIsDivisibleBy3() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }
    // Test Buzz if input = 5
     @Test
    void shouldReturnBuzzWhenNumberIsDivisibleBy5() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }
}