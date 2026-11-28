package lab2;

import java.math.BigInteger;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Lab2Test {
    private static final String THOUSANDTH_FIBONACCI =
            "434665576869374564356885276750406258025646605173717804024817290895365554"
            + "179490518904038798400792551692959225930803226347752096896232398733224711"
            + "61642996440906533187938298969649928516003704476137795166849228875";

    private final Calculator calculator = new Calculator();

    @ParameterizedTest
    @CsvSource({
        "2, 1, 2", "2, 10, 1024", "0, 5, 0", "1, 100, 1",
        "-2, 3, -8", "-2, 4, 16", "0.5, 3, 0.125", "2, 60, 1152921504606846976"
    })
    void powReturnsPower(double x, int n, double expected) {
        assertEquals(expected, Lab2.pow(x, n));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void powRejectsNonNaturalExponents(int n) {
        assertThrows(IllegalArgumentException.class, () -> Lab2.pow(2, n));
    }

    @ParameterizedTest
    @CsvSource({
        "48, 18, 6", "18, 48, 6", "7, 13, 1", "12, 36, 12", "10, 10, 10",
        "0, 9, 9", "9, 0, 9", "0, 0, 0", "9223372036854775807, 7, 7"
    })
    void gcdReturnsGreatestCommonDivisor(long a, long b, long expected) {
        assertEquals(expected, Lab2.gcd(a, b));
    }

    @ParameterizedTest
    @CsvSource({"-1, 6", "6, -1"})
    void gcdRejectsNegativeNumbers(long a, long b) {
        assertThrows(IllegalArgumentException.class, () -> Lab2.gcd(a, b));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0", "7, 7", "11111, 1", "9876, 6", "1689, 1", "96489, 4",
        "506, 0", "50, 0", "9223372036854775807, 0"
    })
    void minDigitReturnsSmallestDigit(long value, int expected) {
        assertEquals(expected, Lab2.minDigit(value));
    }

    @Test
    void minDigitRejectsNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> Lab2.minDigit(-1));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0", "1, 1", "2, 1", "3, 2", "10, 55", "79, 14472334024676221",
        "1000, " + THOUSANDTH_FIBONACCI
    })
    void fibbReturnsExactFibonacciNumber(int n, String expected) {
        assertEquals(new BigInteger(expected), Lab2.fibb(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 1001})
    void fibbRejectsOutOfRangeIndices(int n) {
        assertThrows(IllegalArgumentException.class, () -> Lab2.fibb(n));
    }

    @ParameterizedTest
    @CsvSource({
        "1, была найдена, запись", "21, была найдена, запись", "101, была найдена, запись",
        "2, было найдено, записи", "3, было найдено, записи", "4, было найдено, записи",
        "22, было найдено, записи", "23, было найдено, записи", "24, было найдено, записи",
        "104, было найдено, записи", "0, было найдено, записей", "5, было найдено, записей",
        "6, было найдено, записей", "7, было найдено, записей", "8, было найдено, записей",
        "9, было найдено, записей", "10, было найдено, записей", "11, было найдено, записей",
        "12, было найдено, записей", "13, было найдено, записей", "14, было найдено, записей",
        "19, было найдено, записей", "20, было найдено, записей", "25, было найдено, записей",
        "100, было найдено, записей", "111, было найдено, записей", "112, было найдено, записей",
        "113, было найдено, записей", "114, было найдено, записей"
    })
    void pluralizeRecordsUsesCorrectForms(long n, String verb, String noun) {
        assertEquals("В результате выполнения запроса " + verb + " " + n + " " + noun,
                Lab2.pluralizeRecords(n));
    }

    @Test
    void pluralizeRecordsHandlesArbitrarilyLargeCounts() {
        BigInteger count = new BigInteger("100000000000000000001");
        assertEquals("В результате выполнения запроса была найдена 100000000000000000001 запись",
                Lab2.pluralizeRecords(count));
    }

    @Test
    void pluralizeRecordsRejectsNegativeCounts() {
        assertThrows(IllegalArgumentException.class, () -> Lab2.pluralizeRecords(-1));
    }

    @ParameterizedTest
    @MethodSource("sortingCases")
    void sortIsAscendingAndPreservesInput(Object[] scores, int[] expectedOrder) {
        Map<?, ?>[] input = new Map<?, ?>[scores.length];
        for (int i = 0; i < scores.length; i++) {
            input[i] = Map.of("id", i, "score", scores[i]);
        }
        Map<?, ?>[] original = input.clone();
        Map<?, ?>[] expected = new Map<?, ?>[expectedOrder.length];
        for (int i = 0; i < expectedOrder.length; i++) {
            expected[i] = original[expectedOrder[i]];
        }

        Map<?, ?>[] sorted = Lab2.getSortedArray(input, "score");

        assertNotSame(input, sorted);
        assertArrayEquals(expected, sorted);
        assertArrayEquals(original, input);
    }

    static Stream<Arguments> sortingCases() {
        return Stream.of(
                Arguments.of(new Object[0], new int[0]),
                Arguments.of(new Object[] {2}, new int[] {0}),
                Arguments.of(new Object[] {-2, 3.5, 3.5, 10}, new int[] {0, 1, 2, 3}),
                Arguments.of(new Object[] {10, 0, -2}, new int[] {2, 1, 0}),
                Arguments.of(new Object[] {4, 2, 4, 1, 2}, new int[] {3, 1, 4, 0, 2}),
                Arguments.of(new Object[] {"Вера", "Анна", "Борис", "Анна"}, new int[] {1, 3, 2, 0}),
                Arguments.of(new Object[] {"Борис", "Бо", "Анна"}, new int[] {2, 1, 0}),
                Arguments.of(new Object[] {"10", 2, "2", 10}, new int[] {1, 3, 0, 2}),
                Arguments.of(new Object[] {Long.MAX_VALUE, Long.MAX_VALUE - 1}, new int[] {1, 0})
        );
    }

    @Test
    void sortUsesTheRequestedKey() {
        Map<?, ?> anna = Map.of("name", "Анна", "age", 28);
        Map<?, ?> boris = Map.of("name", "Борис", "age", 19);
        Map<?, ?>[] input = {boris, anna};

        assertArrayEquals(new Map<?, ?>[] {anna, boris}, Lab2.getSortedArray(input, "name"));
        assertArrayEquals(new Map<?, ?>[] {boris, anna}, Lab2.getSortedArray(input, "age"));
    }

    @ParameterizedTest
    @MethodSource("cipherCases")
    void cesarEncodesAndDecodes(String plain, int shift, String encoded) {
        assertEquals(encoded, Lab2.cesar(plain, shift, "encode"));
        assertEquals(plain, Lab2.cesar(encoded, shift, "decode"));
    }

    static Stream<Arguments> cipherCases() {
        return Stream.of(
                Arguments.of("", 8, ""),
                Arguments.of("хакуна матата", 8, "эзтыхз фзъзъз"),
                Arguments.of("Ёж, Я! Hello 42 🚀", 1, "Жз, А! Hello 42 🚀"),
                Arguments.of("Ее", 1, "Ёё"),
                Arguments.of("Аа", -1, "Яя"),
                Arguments.of("Аа", -34, "Яя"),
                Arguments.of("Аа", 34, "Бб"),
                Arguments.of("Аа", Integer.MIN_VALUE, "Юю"),
                Arguments.of("Привет!", 0, "Привет!"),
                Arguments.of("Привет!", 33, "Привет!"),
                Arguments.of("Hello 42 🚀", 8, "Hello 42 🚀")
        );
    }

    @Test
    void cesarRejectsUnknownActions() {
        assertThrows(IllegalArgumentException.class, () -> Lab2.cesar("текст", 1, "encrypt"));
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-2, 3, 1", "0, 3, 3", "0.5, 1.25, 1.75"})
    void calculatorAdds(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @ParameterizedTest
    @CsvSource({"7, 3, 4", "2, 5, -3", "2, -5, 7", "0, 0, 0"})
    void calculatorSubtracts(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b));
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 6", "-2, 3, -6", "-2, -3, 6", "0, 5, 0", "0.5, 4, 2"})
    void calculatorMultiplies(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b));
    }

    @ParameterizedTest
    @CsvSource({"12, 3, 4", "-12, 3, -4", "1, 4, 0.25", "0, 3, 0"})
    void calculatorDivides(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b));
    }

    @ParameterizedTest
    @CsvSource({"1, 0", "0, 0", "1, -0.0"})
    void calculatorRejectsDivisionByZero(double a, double b) {
        assertThrows(ArithmeticException.class, () -> calculator.divide(a, b));
    }

    @ParameterizedTest
    @CsvSource({
        "-7, false", "0, false", "1, false", "2, true", "3, true", "4, false",
        "9, false", "21, false", "25, false", "49, false", "97, true", "997, true",
        "2147483647, true", "9223372036854775807, false"
    })
    void isPrimeRecognizesPrimeNumbers(long n, boolean expected) {
        assertEquals(expected, Lab2.isPrime(n));
    }
}
