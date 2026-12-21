// Студент с сумкой
public class Student {
    private String name;   // имя студента
    private int bagSize;   // размер сумки в литрах

    // Конструктор: создаёт студента и сразу проверяет данные
    public Student(String name, int bagSize) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name cannot be empty");
        }
        this.name = name;
        setBagSize(bagSize);   // проверка размера сумки внутри сеттера
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    // Сеттер не пропускает неправильный размер
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        this.bagSize = size;
    }
}
