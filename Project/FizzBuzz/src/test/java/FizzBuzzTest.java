import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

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

    // Test normal number (not divisible by 3 or 5)
    @Test
    void shouldReturnNumberAsStringWhenNotDivisibleBy3Or5() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("4", FizzBuzz.convert(4));
        assertEquals("7", FizzBuzz.convert(7));
        assertEquals("98", FizzBuzz.convert(98));
    }

    // Test other multiples and boundary values in range 1-100
    @Test
    void shouldHandleOtherMultiplesAndBoundariesUpTo100() {
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(99));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(100));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

    // Test printing FizzBuzz output from 1 to 100
    @Test
    void shouldPrintFizzBuzzFrom1To100() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream, true, StandardCharsets.UTF_8));
        try {
            FizzBuzz.main(new String[] {});
        } finally {
            System.setOut(originalOut);
        }

        List<String> lines = outputStream.toString(StandardCharsets.UTF_8).lines().toList();
        assertEquals(100, lines.size(), "Output should contain exactly 100 lines");

        for (int i = 1; i <= 100; i++) {
            String expected;
            if (i % 15 == 0) {
                expected = "FizzBuzz";
            } else if (i % 3 == 0) {
                expected = "Fizz";
            } else if (i % 5 == 0) {
                expected = "Buzz";
            } else {
                expected = String.valueOf(i);
            }
            assertEquals(expected, lines.get(i - 1), "Line " + i + " should be " + expected);
        }
    }
}