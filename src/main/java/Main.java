
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Проверка Stack<Integer>
        System.out.println("Стек Integer");

        Stack<Integer> intStack = new Stack<Integer>();

        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        System.out.println("Стек: " + intStack);
        System.out.println("Верхний элемент: " + intStack.peek());
        System.out.println("Извлечённый элемент: " + intStack.pop());
        System.out.println("Размер: " + intStack.size());

        // Проверка Stack<String>
        System.out.println("\nСтек String");

        Stack<String> stringStack = new Stack<String>();

        stringStack.push("Java");
        stringStack.push("Python");
        stringStack.push("C++");

        System.out.println("Стек: " + stringStack);
        System.out.println("Извлечённый элемент: " + stringStack.pop());

        // Проверка PECS
        System.out.println("\nПроверка PECS");

        List<Integer> numbers = Arrays.asList(40, 50, 60);
        intStack.pushAll(numbers);

        System.out.println("Стек после добавления: " + intStack);

        // Проверка max() для Integer
        System.out.println("\n=== Поиск максимума ===");

        List<Integer> integerList =
                Arrays.asList(15, 80, 25, 100, 45);

        System.out.println("Максимальное число: " +
                LibraryUtils.max(integerList));

        // Проверка max() для String
        List<String> stringList =
                Arrays.asList("Java", "Python", "C++", "JavaScript");

        System.out.println("Максимальная строка: " +
                LibraryUtils.max(stringList));

        // Проверка Pair
        System.out.println("\n=== Проверка Pair ===");

        Pair<String, Integer> book =
                Pair.of("Java для начинающих", 2024);

        System.out.println("Пара: " + book);
        System.out.println("Название: " + book.getFirst());
        System.out.println("Год: " + book.getSecond());

        Pair<Integer, String> student =
                Pair.of(101, "Иван");

        System.out.println("Студент: " + student);

        // Проверка исключения
        System.out.println("\n=== Проверка исключения ===");

        Stack<Integer> emptyStack = new Stack<Integer>();

        try {
            emptyStack.pop();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
