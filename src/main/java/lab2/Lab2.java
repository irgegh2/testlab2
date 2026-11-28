package lab2;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Map;

public final class Lab2 {
    private static final String LOWERCASE = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPERCASE = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    private Lab2() {
    }

    public static double pow(double x, int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Степень должна быть натуральным числом.");
        }

        double result = x;
        for (int i = 1; i < n; i++) {
            result *= x;
        }
        return result;
    }

    public static long gcd(long a, long b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Оба числа должны быть неотрицательными.");
        }

        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static int minDigit(long x) {
        if (x < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным.");
        }

        int minimum = (int) (x % 10);
        while (x >= 10 && minimum > 0) {
            x /= 10;
            int digit = (int) (x % 10);
            if (digit < minimum) {
                minimum = digit;
            }
        }
        return minimum;
    }

    public static BigInteger fibb(int n) {
        if (n < 0 || n > 1000) {
            throw new IllegalArgumentException("Номер числа Фибоначчи должен быть от 0 до 1000.");
        }

        BigInteger current = BigInteger.ZERO;
        BigInteger next = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger sum = current.add(next);
            current = next;
            next = sum;
        }
        return current;
    }

    public static String pluralizeRecords(long n) {
        return pluralizeRecords(BigInteger.valueOf(n));
    }

    public static String pluralizeRecords(BigInteger n) {
        if (n.signum() < 0) {
            throw new IllegalArgumentException("Количество записей должно быть неотрицательным.");
        }

        int lastTwoDigits = n.mod(BigInteger.valueOf(100)).intValue();
        int lastDigit = lastTwoDigits % 10;

        String wording = "было найдено " + n + " записей";
        if (lastTwoDigits < 11 || lastTwoDigits > 14) {
            if (lastDigit == 1) {
                wording = "была найдена " + n + " запись";
            } else if (lastDigit >= 2 && lastDigit <= 4) {
                wording = "было найдено " + n + " записи";
            }
        }
        return "В результате выполнения запроса " + wording;
    }

    public static Map<?, ?>[] getSortedArray(Map<?, ?>[] array, String key) {
        Map<?, ?>[] sorted = new Map<?, ?>[array.length];

        for (int i = 0; i < array.length; i++) {
            Map<?, ?> item = array[i];
            Object value = item.get(key);
            int position = i;

            while (position > 0 && comesAfter(sorted[position - 1].get(key), value)) {
                sorted[position] = sorted[position - 1];
                position--;
            }
            sorted[position] = item;
        }
        return sorted;
    }

    private static boolean comesAfter(Object previous, Object value) {
        if (previous instanceof Number left && value instanceof Number right) {
            // Сохраняем точность при сравнении длинных целых и дробных чисел.
            BigDecimal leftDecimal = new BigDecimal(left.toString());
            BigDecimal rightDecimal = new BigDecimal(right.toString());
            return leftDecimal.compareTo(rightDecimal) > 0;
        }

        if (previous instanceof String left && value instanceof String right) {
            for (int i = 0; i < left.length() && i < right.length(); i++) {
                if (left.charAt(i) != right.charAt(i)) {
                    return left.charAt(i) > right.charAt(i);
                }
            }
            return left.length() > right.length();
        }

        return previous instanceof String;
    }

    public static String cesar(String str, int shift, String action) {
        boolean encode = "encode".equals(action);
        if (!encode && !"decode".equals(action)) {
            throw new IllegalArgumentException("Допустимые действия — encode и decode.");
        }

        int size = LOWERCASE.length();
        int offset = shift % size;
        if (!encode) {
            offset = -offset;
        }
        offset = (offset + size) % size;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char character = str.charAt(i);
            String alphabet = UPPERCASE.indexOf(character) >= 0 ? UPPERCASE : LOWERCASE;
            int index = alphabet.indexOf(character);
            result.append(index == -1 ? character : alphabet.charAt((index + offset) % size));
        }
        return result.toString();
    }

    // «эзтыхз фзъзъз» при сдвиге 8 расшифровывается как «хакуна матата».

    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }

        for (long divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Map<?, ?>[] people = {
            Map.of("name", "Анна", "age", 28),
            Map.of("name", "Борис", "age", 19),
            Map.of("name", "Вера", "age", 24)
        };

        System.out.println("Исходный массив " + Arrays.toString(people));
        System.out.println("Массив после сортировки по возрасту "
                + Arrays.toString(getSortedArray(people, "age")));
    }
}
