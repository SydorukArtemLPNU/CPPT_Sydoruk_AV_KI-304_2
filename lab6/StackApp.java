package KI304.Sydoruk.lab6;

/**
 * Клас StackApp є драйвером для тестування роботи параметризованого стеку.
 * Демонструє роботу з різними типами об’єктів (Book, Student).
 */
public class StackApp {
    public static void main(String[] args) {
        // === Стек книг ===
        GenericStack<Book> bookStack = new GenericStack<>();
        bookStack.push(new Book("Clean Code", 450));
        bookStack.push(new Book("Algorithms", 300));
        bookStack.push(new Book("Java Basics", 500));

        System.out.println("Мінімальна книга за кількістю сторінок: " + bookStack.findMin());
        System.out.println("Остання книга у стеку: " + bookStack.peek());
        bookStack.pop();
        System.out.println("Після видалення елемента — розмір стеку: " + bookStack.size());

        System.out.println("\n====================\n");

        // === Стек студентів ===
        GenericStack<Student> studentStack = new GenericStack<>();
        studentStack.push(new Student("Артем", 90.5));
        studentStack.push(new Student("Марко", 78.2));
        studentStack.push(new Student("Дмитро", 95.0));

        System.out.println("Мінімальний студент за GPA: " + studentStack.findMin());
        System.out.println("Останній студент у стеку: " + studentStack.peek());
        studentStack.pop();
        System.out.println("Після видалення — розмір стеку: " + studentStack.size());
    }
}
