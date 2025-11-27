package KI304.Sydoruk.lab6;

/**
 * Клас Student представляє студента з іменем та середнім балом.
 */
public class Student implements Comparable<Student> {
    private String name;
    private double gpa;

    /**
     * Конструктор для створення студента.
     *
     * @param name ім'я студента
     * @param gpa середній бал
     */
    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }

    @Override
    public String toString() {
        return String.format("Студент: %s (GPA %.2f)", name, gpa);
    }
}
