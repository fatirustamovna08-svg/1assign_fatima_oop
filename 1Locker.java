// Один шкафчик
public class Locker {
    private int number;     // номер шкафчика: 1, 2, 3...
    private int size;       // размер в литрах
    private Student owner;  // кто занял шкафчик (null = свободен)

    public Locker(int number, int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;   // новый шкафчик всегда свободен
    }

    // Свободен ли шкафчик?
    public boolean isFree() {
        return owner == null;
    }

    // Положить сумку студента в шкафчик
    public void put(Student student) {
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("bag does not fit in locker " + number);
        }
        owner = student;
    }

    // Забрать сумку: шкафчик снова свободен
    public void take() {
        owner = null;
    }

    // Сколько литров осталось пустыми
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    // Начало строки для вывода, например "Locker 2 (20 l): "
    // Используется в status и report, чтобы не повторять код
    public String getLabel() {
        return "Locker " + number + " (" + size + " l): ";
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}
