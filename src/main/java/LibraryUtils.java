
import java.util.List;
import java.util.NoSuchElementException;

public class LibraryUtils {

    public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) { //проверка списка
            throw new NoSuchElementException("Список пуст!");
        }
        //принимаем первый эл за макс
        T maximum = list.get(0);
        //перебор элементов
        for (T element : list) {
            if (element.compareTo(maximum) > 0) { //сравнение эл текущего с макс
                maximum = element;
            }
        }

        return maximum;
    }
}
