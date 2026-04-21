import java.util.*;
import java.util.stream.Collectors;

// Simple User class for demonstration
class User {
    private int id;
    private String name;
    private String email;
    private int age;

    public User(int id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}

// CRUD Operations using Stream API and Collections
public class CrudOperations {

    private static List<User> userDatabase = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== CRUD Operations with Stream API ===\n");

        // CREATE - Adding users to the collection
        create();

        // READ - Retrieving users using various stream operations
        read();

        // UPDATE - Modifying user data
        update();

        // DELETE - Removing users from the collection
        delete();
    }

    // CREATE Operation
    private static void create() {
        System.out.println("--- CREATE Operation ---");
        userDatabase.add(new User(1, "Alice Johnson", "alice@example.com", 28));
        userDatabase.add(new User(2, "Bob Smith", "bob@example.com", 35));
        userDatabase.add(new User(3, "Charlie Brown", "charlie@example.com", 22));
        userDatabase.add(new User(4, "Diana Prince", "diana@example.com", 30));
        userDatabase.add(new User(5, "Eve Wilson", "eve@example.com", 26));

        System.out.println("Created 5 users successfully!");
        System.out.println();
    }

    // READ Operation
    private static void read() {
        System.out.println("--- READ Operation ---");

        // 1. Display all users
        System.out.println("\n1. All Users:");
        userDatabase.stream()
                .forEach(System.out::println);

        // 2. Find user by ID using filter
        System.out.println("\n2. Find user with ID 3:");
        userDatabase.stream()
                .filter(user -> user.getId() == 3)
                .forEach(System.out::println);

        // 3. Get all users older than 25
        System.out.println("\n3. Users older than 25:");
        userDatabase.stream()
                .filter(user -> user.getAge() > 25)
                .forEach(System.out::println);

        // 4. Get only names of all users
        System.out.println("\n4. All user names:");
        userDatabase.stream()
                .map(User::getName)
                .forEach(System.out::println);

        // 5. Get users sorted by age
        System.out.println("\n5. Users sorted by age:");
        userDatabase.stream()
                .sorted(Comparator.comparingInt(User::getAge))
                .forEach(System.out::println);

        // 6. Count total users
        System.out.println("\n6. Total users: " + userDatabase.stream().count());

        // 7. Find user with minimum age
        System.out.println("\n7. User with minimum age:");
        userDatabase.stream()
                .min(Comparator.comparingInt(User::getAge))
                .ifPresent(System.out::println);

        // 8. Collect users into a list with age > 27
        System.out.println("\n8. Users with age > 27:");
        List<User> filteredUsers = userDatabase.stream()
                .filter(user -> user.getAge() > 27)
                .collect(Collectors.toList());
        filteredUsers.forEach(System.out::println);

        System.out.println();
    }

    // UPDATE Operation
    private static void update() {
        System.out.println("--- UPDATE Operation ---");

        // 1. Update specific user by ID
        System.out.println("\n1. Before update - User ID 2:");
        userDatabase.stream()
                .filter(user -> user.getId() == 2)
                .forEach(System.out::println);

        userDatabase.stream()
                .filter(user -> user.getId() == 2)
                .forEach(user -> {
                    user.setName("Bob Updated");
                    user.setAge(36);
                });

        System.out.println("After update - User ID 2:");
        userDatabase.stream()
                .filter(user -> user.getId() == 2)
                .forEach(System.out::println);

        // 2. Update age for all users (increase by 1)
        System.out.println("\n2. Increase all ages by 1:");
        userDatabase.forEach(user -> user.setAge(user.getAge() + 1));
        userDatabase.forEach(System.out::println);

        System.out.println();
    }

    // DELETE Operation
    private static void delete() {
        System.out.println("--- DELETE Operation ---");

        System.out.println("\n1. Total users before deletion: " + userDatabase.size());

        // 1. Delete user by ID
        System.out.println("Deleting user with ID 5...");
        userDatabase.removeIf(user -> user.getId() == 5);

        System.out.println("Total users after deletion: " + userDatabase.size());

        // 2. Delete users with age < 25
        System.out.println("\nDeleting users with age < 25...");
        int beforeDelete = userDatabase.size();
        userDatabase.removeIf(user -> user.getAge() < 25);
        System.out.println("Deleted " + (beforeDelete - userDatabase.size()) + " user(s)");

        System.out.println("\nRemaining users:");
        userDatabase.forEach(System.out::println);

        System.out.println();
    }
}
