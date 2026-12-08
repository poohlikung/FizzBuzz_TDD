public class FizzBuzz {
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";
    private static final int FIRST_NUMBER = 1;
    private static final int LAST_NUMBER = 100;

    public static String convert(int number) {
        boolean isFizz = isDivisibleBy(number, FIZZ_DIVISOR);
        boolean isBuzz = isDivisibleBy(number, BUZZ_DIVISOR);

        if (isFizz && isBuzz) {
            return FIZZ + BUZZ;
        }
        if (isFizz) {
            return FIZZ;
        }
        if (isBuzz) {
            return BUZZ;
        }
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int number = FIRST_NUMBER; number <= LAST_NUMBER; number++) {
            System.out.println(convert(number));
        }
    }

    private static boolean isDivisibleBy(int number, int divisor) {
        return number % divisor == 0;
    }
}
