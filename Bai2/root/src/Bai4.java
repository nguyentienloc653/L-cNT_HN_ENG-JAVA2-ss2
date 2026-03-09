import java.util.*;
import java.util.function.*;

class User {
    private final String username;

    public User() {
        this.username = "default";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class Bai4 {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();

        users.add(new User("admin"));
        users.add(new User("guest"));
        users.add(new User("john"));

        Function<User, String> getName = User::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User> createUser = User::new;

        users.stream()
                .map(getName)
                .forEach(print);

        User u = createUser.get();
        print.accept(u.getUsername());
    }
}
