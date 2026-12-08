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

    // Test FizzBuzz if input = 15 (divisible by both 3 and 5)
    @Test
    void shouldReturnFizzBuzzWhenNumberIsDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }
}