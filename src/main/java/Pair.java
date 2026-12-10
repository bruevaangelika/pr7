
public class Pair<A, B> {
    private final A first; //первое знач
    private final B second; //второе знач
    //конструктор
    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }
    //фабричный метод
    public static <A, B> Pair<A, B> of(A first, B second) { //вместо обычного создания объекта можно написать короче
        return new Pair<A, B>(first, second);
    }
    //геттеры
    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
