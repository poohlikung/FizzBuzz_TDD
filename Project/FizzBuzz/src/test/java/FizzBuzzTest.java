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

    // Test Buzz with other multiples of 5 (not 15, because 15 is FizzBuzz)
    @Test
    void shouldReturnBuzzForOtherMultiplesOf5() {
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }
}