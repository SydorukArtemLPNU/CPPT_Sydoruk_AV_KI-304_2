package KI304.Sydoruk.lab6;

import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * Параметризований клас GenericStack реалізує предметну область стеку.
 * <p>Стек працює за принципом LIFO (Last In - First Out).</p>
 *
 * @param <T> тип елементів, що зберігаються у стеку, який реалізує Comparable
 */
public class GenericStack<T extends Comparable<T>> {
    private ArrayList<T> stackList;

    /**
     * Конструктор за замовчуванням — створює порожній стек.
     */
    public GenericStack() {
        stackList = new ArrayList<>();
    }

    /**
     * Додає елемент до стеку (операція push).
     *
     * @param element елемент для додавання
     */
    public void push(T element) {
        stackList.add(element);
    }

    /**
     * Виймає останній елемент зі стеку (операція pop).
     *
     * @return елемент, що був останнім доданим
     * @throws EmptyStackException якщо стек порожній
     */
    public T pop() {
        if (stackList.isEmpty()) {
            throw new EmptyStackException();
        }
        return stackList.remove(stackList.size() - 1);
    }

    /**
     * Повертає останній елемент без видалення (операція peek).
     *
     * @return останній елемент у стеку
     * @throws EmptyStackException якщо стек порожній
     */
    public T peek() {
        if (stackList.isEmpty()) {
            throw new EmptyStackException();
        }
        return stackList.get(stackList.size() - 1);
    }

    /**
     * Повертає кількість елементів у стеку.
     *
     * @return розмір стеку
     */
    public int size() {
        return stackList.size();
    }

    /**
     * Знаходить мінімальний елемент у стеку (для парного варіанту).
     *
     * @return мінімальний елемент
     * @throws EmptyStackException якщо стек порожній
     */
    public T findMin() {
        if (stackList.isEmpty()) {
            throw new EmptyStackException();
        }

        T min = stackList.get(0);
        for (T element : stackList) {
            if (element.compareTo(min) < 0) {
                min = element;
            }
        }
        return min;
    }

    /**
     * Перевіряє, чи стек порожній.
     *
     * @return true, якщо стек порожній
     */
    public boolean isEmpty() {
        return stackList.isEmpty();
    }
}
