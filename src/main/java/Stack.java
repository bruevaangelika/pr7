
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Stack<T> {
    private final List<T> elements = new ArrayList<T>(); //создает список, в котором будут храниться эл стека
    //добавление нового элемента в стек
    public void push(T element) {
        elements.add(element); //добавление эл в конец
    }

    public T pop() {
        if (isEmpty()) { //проверка, пустой ли стек
            throw new NoSuchElementException("Стек пуст!");
        }
        return elements.remove(elements.size() - 1); //возвр кол-во эл
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст!");
        }
        return elements.get(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    //для PECS
    public void pushAll(Iterable<? extends T> source) {
        for (T element : source) {
            push(element);
        }
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
