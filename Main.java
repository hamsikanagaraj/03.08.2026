import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Java Assignment Tasks Menu ===");
            System.out.println("1. String Operations");
            System.out.println("2. String Comparison");
            System.out.println("3. StringBuilder Demo");
            System.out.println("4. StringBuffer Demo");
            System.out.println("5. Word Counter");
            System.out.println("6. Student List using ArrayList");
            System.out.println("7. Employee Directory using HashMap");
            System.out.println("8. Library System using HashSet");
            System.out.println("9. Queue Management");
            System.out.println("10. Priority Queue");
            System.out.println("11. Generic Box Class");
            System.out.println("12. Generic Method Demo");
            System.out.println("13. Generic Calculator Demo");
            System.out.println("14. Divide Two Numbers");
            System.out.println("15. Array Exception Demo");
            System.out.println("16. Multiple Catch Demo");
            System.out.println("17. Custom Exception Demo");
            System.out.println("18. Banking System Demo");
            System.out.println("19. Create a Thread");
            System.out.println("20. Runnable Interface Demo");
            System.out.println("21. Two Threads (Even and Odd)");
            System.out.println("22. Thread Sleep Countdown");
            System.out.println("23. Producer-Consumer Simulation");
            System.out.println("24. Thread Synchronization Demo");
            System.out.println("25. Mini Ticket Booking System");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int option = readInt(sc);
            switch (option) {
                case 1 -> stringOperations(sc);
                case 2 -> stringComparison(sc);
                case 3 -> stringBuilderDemo();
                case 4 -> stringBufferDemo();
                case 5 -> wordCounter(sc);
                case 6 -> studentListDemo(sc);
                case 7 -> employeeDirectoryDemo(sc);
                case 8 -> librarySystemDemo(sc);
                case 9 -> queueManagementDemo(sc);
                case 10 -> priorityQueueDemo();
                case 11 -> genericBoxDemo();
                case 12 -> genericMethodDemo();
                case 13 -> genericCalculatorDemo();
                case 14 -> divideTwoNumbersDemo(sc);
                case 15 -> arrayExceptionDemo();
                case 16 -> multipleCatchDemo(sc);
                case 17 -> customExceptionDemo(sc);
                case 18 -> bankingSystemDemo(sc);
                case 19 -> createThreadDemo();
                case 20 -> runnableDemo();
                case 21 -> twoThreadsDemo();
                case 22 -> threadSleepDemo();
                case 23 -> producerConsumerDemo();
                case 24 -> threadSynchronizationDemo();
                case 25 -> ticketBookingSystemDemo();
                case 0 -> {
                    System.out.println("Exiting. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static void stringOperations(Scanner sc) {
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println("Length: " + input.length());
        if (!input.isEmpty()) {
            System.out.println("First Character: " + input.charAt(0));
            System.out.println("Last Character: " + input.charAt(input.length() - 1));
        }
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Lowercase: " + input.toLowerCase());
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed: " + reversed);
        System.out.println("Is Palindrome: " + input.equalsIgnoreCase(reversed));
    }

    private static void stringComparison(Scanner sc) {
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();
        System.out.println("Using == : " + (s1 == s2));
        System.out.println("Using equals() : " + s1.equals(s2));
        System.out.println("Using equalsIgnoreCase() : " + s1.equalsIgnoreCase(s2));
        System.out.println("Using compareTo() : " + s1.compareTo(s2));
        System.out.println("Explanation: == checks reference equality, equals() checks value equality, equalsIgnoreCase() checks value ignoring case, compareTo() checks lexicographic order.");
    }

    private static void stringBuilderDemo() {
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("Original: " + sb);
        sb.append(" Programming");
        System.out.println("After append: " + sb);
        sb.insert(4, " Language");
        System.out.println("After insert: " + sb);
        sb.delete(4, 14);
        System.out.println("After delete: " + sb);
        sb.replace(0, 4, "Kotlin");
        System.out.println("After replace: " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);
    }

    private static void stringBufferDemo() {
        StringBuffer sb = new StringBuffer("ThreadSafe");
        System.out.println("Original: " + sb);
        sb.append(" Buffer");
        System.out.println("After append: " + sb);
        sb.insert(10, " Demo");
        System.out.println("After insert: " + sb);
        sb.delete(6, 10);
        System.out.println("After delete: " + sb);
        sb.replace(0, 6, "Safe");
        System.out.println("After replace: " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);
        System.out.println("Note: StringBuffer is synchronized and thread-safe while StringBuilder is not.");
    }

    private static void wordCounter(Scanner sc) {
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        String[] words = sentence.trim().isEmpty() ? new String[0] : sentence.trim().split("\\s+");
        int vowels = 0, consonants = 0, digits = 0, specials = 0;
        for (char ch : sentence.toCharArray()) {
            if (Character.isLetter(ch)) {
                if ("AEIOUaeiou".indexOf(ch) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (!Character.isWhitespace(ch)) {
                specials++;
            }
        }
        System.out.println("Total words: " + words.length);
        System.out.println("Total vowels: " + vowels);
        System.out.println("Total consonants: " + consonants);
        System.out.println("Total digits: " + digits);
        System.out.println("Total special characters: " + specials);
    }

    private static void studentListDemo(Scanner sc) {
        List<String> students = new ArrayList<>();
        students.add("Aarav");
        students.add("Divya");
        students.add("Karan");
        students.add("Meera");
        System.out.println("Students added: " + students);
        System.out.print("Search student by name: ");
        String search = sc.nextLine();
        if (students.contains(search)) {
            System.out.println(search + " found.");
        } else {
            System.out.println(search + " not found.");
        }
        System.out.print("Enter name to remove: ");
        String removeName = sc.nextLine();
        if (students.remove(removeName)) {
            System.out.println(removeName + " removed.");
        } else {
            System.out.println(removeName + " not found.");
        }
        Collections.sort(students);
        System.out.println("Sorted students: " + students);
    }

    private static void employeeDirectoryDemo(Scanner sc) {
        Map<Integer, String> employees = new HashMap<>();
        employees.put(101, "Anita");
        employees.put(102, "Rohan");
        employees.put(103, "Sneha");
        System.out.println("Employees: " + employees);
        System.out.print("Enter ID to search: ");
        int searchId = readInt(sc);
        System.out.println("Search result: " + employees.getOrDefault(searchId, "Not found"));
        System.out.print("Enter ID to update: ");
        int updateId = readInt(sc);
        System.out.print("Enter new name: ");
        String newName = sc.nextLine();
        if (employees.containsKey(updateId)) {
            employees.put(updateId, newName);
            System.out.println("Updated: " + employees);
        } else {
            System.out.println("Employee ID not found.");
        }
        System.out.print("Enter ID to delete: ");
        int deleteId = readInt(sc);
        if (employees.remove(deleteId) != null) {
            System.out.println("Deleted. Remaining: " + employees);
        } else {
            System.out.println("ID not found.");
        }
    }

    private static void librarySystemDemo(Scanner sc) {
        Set<String> books = new HashSet<>();
        books.add("Core Java");
        books.add("Data Structures");
        books.add("Algorithms");
        books.add("Core Java");
        books.add("Design Patterns");
        System.out.println("Unique books: " + books);
        System.out.print("Add a new book name: ");
        String book = sc.nextLine();
        if (books.add(book)) {
            System.out.println("Added: " + book);
        } else {
            System.out.println("Duplicate book ignored: " + book);
        }
        System.out.println("Total unique books: " + books.size());
    }

    private static void queueManagementDemo(Scanner sc) {
        Queue<String> queue = new LinkedList<>();
        queue.add("Customer1");
        queue.add("Customer2");
        queue.add("Customer3");
        System.out.println("Queue: " + queue);
        System.out.print("Add customer name: ");
        queue.add(sc.nextLine());
        System.out.println("Next customer: " + queue.peek());
        System.out.println("Serve customer: " + queue.poll());
        System.out.println("Remaining queue: " + queue);
    }

    private static void priorityQueueDemo() {
        PriorityQueue<Integer> tasks = new PriorityQueue<>();
        tasks.add(5);
        tasks.add(1);
        tasks.add(3);
        tasks.add(2);
        System.out.println("Task priorities inserted: " + tasks);
        System.out.print("Execution order: ");
        while (!tasks.isEmpty()) {
            System.out.print(tasks.poll() + " ");
        }
        System.out.println();
    }

    private static void genericBoxDemo() {
        Box<Integer> intBox = new Box<>(123);
        Box<String> strBox = new Box<>("Hello");
        Box<Double> dblBox = new Box<>(45.67);
        System.out.println("Integer Box: " + intBox.getValue());
        System.out.println("String Box: " + strBox.getValue());
        System.out.println("Double Box: " + dblBox.getValue());
    }

    private static void genericMethodDemo() {
        Integer[] intArray = {1, 2, 3};
        String[] strArray = {"Apple", "Banana", "Cherry"};
        Character[] charArray = {'A', 'B', 'C'};
        System.out.println("Integer array:");
        GenericUtils.printArray(intArray);
        System.out.println("String array:");
        GenericUtils.printArray(strArray);
        System.out.println("Character array:");
        GenericUtils.printArray(charArray);
    }

    private static void genericCalculatorDemo() {
        GenericCalculator<Integer> intCalc = new GenericCalculator<>(50);
        GenericCalculator<String> strCalc = new GenericCalculator<>("Generic");
        System.out.println("Integer value: " + intCalc.getValue());
        System.out.println("String value: " + strCalc.getValue());
    }

    private static void divideTwoNumbersDemo(Scanner sc) {
        try {
            System.out.print("Enter dividend: ");
            int a = readInt(sc);
            System.out.print("Enter divisor: ");
            int b = readInt(sc);
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
    }

    private static void arrayExceptionDemo() {
        int[] arr = {10, 20, 30};
        try {
            System.out.println("Accessing invalid index: " + arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds.");
        }
    }

    private static void multipleCatchDemo(Scanner sc) {
        try {
            System.out.print("Enter numerator: ");
            int num = readInt(sc);
            System.out.print("Enter denominator: ");
            int den = readInt(sc);
            System.out.println("Division result: " + (num / den));
            String text = null;
            System.out.println(text.length());
            int[] arr = {1, 2};
            System.out.println(arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled.");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled.");
        }
    }

    private static void customExceptionDemo(Scanner sc) {
        System.out.print("Enter age: ");
        int age = readInt(sc);
        try {
            if (age < 18) {
                throw new InvalidAgeException("Age must be at least 18.");
            }
            System.out.println("Age accepted: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        }
    }

    private static void bankingSystemDemo(Scanner sc) {
        BankAccount account = new BankAccount(1000);
        System.out.print("Enter deposit amount: ");
        int deposit = readInt(sc);
        account.deposit(deposit);
        System.out.print("Enter withdrawal amount: ");
        int withdraw = readInt(sc);
        try {
            account.withdraw(withdraw);
        } catch (InsufficientFundsException e) {
            System.out.println("InsufficientFundsException: " + e.getMessage());
        }
        System.out.println("Final balance: " + account.getBalance());
    }

    private static void createThreadDemo() {
        ThreadNumbers thread = new ThreadNumbers();
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException ignored) {
        }
    }

    private static void runnableDemo() {
        Thread studentThread = new Thread(new StudentRunnable());
        studentThread.start();
        try {
            studentThread.join();
        } catch (InterruptedException ignored) {
        }
    }

    private static void twoThreadsDemo() {
        Thread evenThread = new Thread(new NumberRunnable(2));
        Thread oddThread = new Thread(new NumberRunnable(1));
        evenThread.start();
        oddThread.start();
        try {
            evenThread.join();
            oddThread.join();
        } catch (InterruptedException ignored) {
        }
    }

    private static void threadSleepDemo() {
        Thread countdown = new Thread(() -> {
            for (int i = 10; i >= 1; i--) {
                System.out.println("Countdown: " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Lift off!");
        });
        countdown.start();
        try {
            countdown.join();
        } catch (InterruptedException ignored) {
        }
    }

    private static void producerConsumerDemo() {
        SharedBuffer buffer = new SharedBuffer();
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                buffer.produce(i);
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                buffer.consume();
            }
        });
        producer.start();
        consumer.start();
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException ignored) {
        }
    }

    private static void threadSynchronizationDemo() {
        SynchronizedBankAccount account = new SynchronizedBankAccount();
        Thread depositor = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                account.deposit(500);
            }
        });
        Thread withdrawer = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                try {
                    account.withdraw(300);
                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
        depositor.start();
        withdrawer.start();
        try {
            depositor.join();
            withdrawer.join();
        } catch (InterruptedException ignored) {
        }
        System.out.println("Final synchronized account balance: " + account.getBalance());
    }

    private static void ticketBookingSystemDemo() {
        TicketBookingSystem bookingSystem = new TicketBookingSystem();
        bookingSystem.addSeat(1);
        bookingSystem.addSeat(2);
        bookingSystem.addSeat(3);
        Thread userA = new Thread(() -> bookingSystem.bookSeat("Alice", 2));
        Thread userB = new Thread(() -> bookingSystem.bookSeat("Bob", 2));
        Thread userC = new Thread(() -> bookingSystem.bookSeat("Charlie", 3));
        userA.start();
        userB.start();
        userC.start();
        try {
            userA.join();
            userB.join();
            userC.join();
        } catch (InterruptedException ignored) {
        }
        System.out.println("Available seats after booking: " + bookingSystem.getAvailableSeats());
    }

    static class Box<T> {
        private final T value;

        public Box(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }
    }

    static class GenericCalculator<T> {
        private final T value;

        public GenericCalculator(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }
    }

    static class GenericUtils {
        public static <T> void printArray(T[] array) {
            for (T item : array) {
                System.out.println(item);
            }
        }
    }

    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private int balance;

        public BankAccount(int balance) {
            this.balance = balance;
        }

        public void deposit(int amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            }
        }

        public void withdraw(int amount) throws InsufficientFundsException {
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds: balance=" + balance + ", requested=" + amount);
            }
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }

        public int getBalance() {
            return balance;
        }
    }

    static class ThreadNumbers extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Thread count: " + i);
            }
        }
    }

    static class StudentRunnable implements Runnable {
        @Override
        public void run() {
            String[] students = {"Aditi", "Manish", "Riya"};
            for (String student : students) {
                System.out.println("Student: " + student);
            }
        }
    }

    static class NumberRunnable implements Runnable {
        private final int start;

        public NumberRunnable(int start) {
            this.start = start;
        }

        @Override
        public void run() {
            for (int i = start; i <= 10; i += 2) {
                System.out.println((start == 1 ? "Odd" : "Even") + " number: " + i);
            }
        }
    }

    static class SharedBuffer {
        private int value;
        private boolean available = false;

        public synchronized void produce(int newValue) {
            while (available) {
                try {
                    wait();
                } catch (InterruptedException ignored) {
                }
            }
            value = newValue;
            available = true;
            System.out.println("Produced: " + newValue);
            notify();
        }

        public synchronized void consume() {
            while (!available) {
                try {
                    wait();
                } catch (InterruptedException ignored) {
                }
            }
            System.out.println("Consumed: " + value);
            available = false;
            notify();
        }
    }

    static class SynchronizedBankAccount {
        private int balance = 0;

        public synchronized void deposit(int amount) {
            balance += amount;
            System.out.println("Deposited (sync): " + amount + " Balance=" + balance);
        }

        public synchronized void withdraw(int amount) throws InsufficientFundsException {
            if (amount > balance) {
                throw new InsufficientFundsException("Cannot withdraw " + amount + ", balance=" + balance);
            }
            balance -= amount;
            System.out.println("Withdrawn (sync): " + amount + " Balance=" + balance);
        }

        public int getBalance() {
            return balance;
        }
    }

    static class TicketBookingSystem {
        private final Map<Integer, Boolean> seats = new HashMap<>();
        private final List<String> users = new ArrayList<>();

        public void addSeat(int seatNumber) {
            seats.put(seatNumber, true);
        }

        public synchronized void bookSeat(String user, int seatNumber) {
            StringBuilder confirmation = new StringBuilder();
            if (!seats.containsKey(seatNumber)) {
                confirmation.append("Seat ").append(seatNumber).append(" does not exist.");
            } else if (!seats.get(seatNumber)) {
                confirmation.append("Seat ").append(seatNumber).append(" is already booked.");
            } else {
                seats.put(seatNumber, false);
                users.add(user);
                confirmation.append("Booking confirmed for ").append(user).append(" on seat ").append(seatNumber).append(".");
            }
            System.out.println(confirmation.toString());
            GenericUtils.printArray(users.toArray(new String[0]));
        }

        public List<Integer> getAvailableSeats() {
            List<Integer> available = new ArrayList<>();
            for (Map.Entry<Integer, Boolean> entry : seats.entrySet()) {
                if (entry.getValue()) {
                    available.add(entry.getKey());
                }
            }
            return available;
        }
    }
}
