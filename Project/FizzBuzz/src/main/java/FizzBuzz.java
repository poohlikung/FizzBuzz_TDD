public class FizzBuzz {
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    public static String convert(int number) {
        if (isDivisibleBy(number, FIZZ_DIVISOR)) {
            return FIZZ;
        }
        if (isDivisibleBy(number, BUZZ_DIVISOR)) {
            return BUZZ;
        }
        return "";
    }

    private static boolean isDivisibleBy(int number, int divisor) {
        return number % divisor == 0;
    }
}
