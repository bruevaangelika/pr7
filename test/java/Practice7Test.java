import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class Practice7Test {

    // 1. Проверка работы стека
    @Test
    void testStack() {
        Stack<Integer> stack = new Stack<Integer>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(3, stack.size());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.peek());
    }

    // 2. Проверка добавления нескольких элементов (PECS)
    @Test
    void testPushAll() {
        Stack<Integer> stack = new Stack<Integer>();

        List<Integer> numbers = Arrays.asList(1, 2, 3);
        stack.pushAll(numbers);

        assertEquals(3, stack.size());
        assertEquals(3, stack.pop());
    }

    // 3. Проверка поиска максимального числа
    @Test
    void testMaxInteger() {
        List<Integer> numbers = Arrays.asList(15, 80, 25, 100, 45);

        assertEquals(100, LibraryUtils.max(numbers));
    }

    // 4. Проверка поиска максимальной строки
    @Test
    void testMaxString() {
        List<String> strings = Arrays.asList("Java", "Python", "C++");

        assertEquals("Python", LibraryUtils.max(strings));
    }

    // 5. Проверка обобщённого класса Pair
    @Test
    void testPair() {
        Pair<String, Integer> pair = Pair.of("Java", 2024);

        assertEquals("Java", pair.getFirst());
        assertEquals(2024, pair.getSecond());
        assertEquals("(Java, 2024)", pair.toString());
    }
}