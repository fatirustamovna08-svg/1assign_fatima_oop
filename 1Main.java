import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int capacity;
        try {
            capacity = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: capacity must be a number");
            return;
        }

        LockerRoom room;
        try {
            room = new LockerRoom(capacity);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        String[] sizes = scanner.nextLine().trim().split("\\s+");
        for (String s : sizes) {
            try {
                room.addLocker(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid locker size " + s);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        room.printStatus();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");

            try {
                if (words[0].equals("put") && words.length == 3) {
                    Student student = new Student(words[1], Integer.parseInt(words[2]));
                    Locker locker = room.put(student);
                    System.out.println(words[1] + " -> locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");

                } else if (words[0].equals("take") && words.length == 2) {
                    Locker locker = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + locker.getNumber());

                } else if (words[0].equals("where") && words.length == 2) {
                    Locker locker = room.findByStudentName(words[1]);
                    if (locker == null) {
                        System.out.println("Error: " + words[1] + " has no locker");
                    } else {
                        System.out.println(words[1] + ": locker " + locker.getNumber());
                    }

                } else if (words[0].equals("status")) {
                    room.printStatus();

                } else if (words[0].equals("report")) {
                    room.printReport();

                } else {
                    System.out.println("Error: unknown command");
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: bag size must be a number");
            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
