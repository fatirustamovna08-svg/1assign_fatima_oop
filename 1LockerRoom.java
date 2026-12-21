public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findByStudentName(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {

        if (findByStudentName(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }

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

    public Locker take(String name) {
        Locker locker = findByStudentName(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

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

    public void printReport() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;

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
