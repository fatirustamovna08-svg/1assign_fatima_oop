// Раздевалка: хранит все шкафчики в массиве
public class LockerRoom {
    private Locker[] lockers;  // массив шкафчиков
    private int count;         // сколько шкафчиков уже добавлено

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    // Добавить новый шкафчик. Его номер = count + 1
    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // Найти шкафчик студента по имени. Если нет — вернуть null
    public Locker findByStudentName(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    // Дать студенту шкафчик (правила 2 и 3)
    public Locker put(Student student) {
        // Правило 3: у студента может быть только один шкафчик
        if (findByStudentName(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }

        // Правило 2: ищем самый маленький свободный шкафчик, в который влезает сумка.
        // Идём по порядку и меняем best только если нашли СТРОГО меньше (<),
        // поэтому при одинаковом размере остаётся шкафчик с меньшим номером.
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            boolean fits = l.isFree() && l.getSize() >= student.getBagSize();
            if (fits && (best == null || l.getSize() < best.getSize())) {
                best = l;
            }
        }

        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    // Студент забирает сумку
    public Locker take(String name) {
        Locker locker = findByStudentName(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    // Команда status: просто список шкафчиков
    public void printStatus() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println(l.getLabel() + "free");
            } else {
                Student s = l.getOwner();
                System.out.println(l.getLabel() + s.getName() + ", bag " + s.getBagSize() + " l");
            }
        }
    }

    // Команда report: список + пустое место + итоги
    public void printReport() {
        int occupied = 0;        // сколько шкафчиков занято
        int freeVolume = 0;      // объём свободных шкафчиков
        int occupiedVolume = 0;  // объём занятых шкафчиков
        int bags = 0;            // сумма всех сумок
        int empty = 0;           // пустое место в занятых шкафчиках

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                freeVolume += l.getSize();
                System.out.println(l.getLabel() + "free");
            } else {
                Student s = l.getOwner();
                occupied++;
                occupiedVolume += l.getSize();
                bags += s.getBagSize();
                empty += l.getEmptySpace();
                System.out.println(l.getLabel() + s.getName() + ", bag " + s.getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l");
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bags + " l, empty " + empty + " l)");
    }
}
