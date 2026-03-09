import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// viết class cho User
class User {
    String username;
    String role;
    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }
}

public class Ex01 {
    public static void main(String[] args) {
        // sử dung interdace funcional để kiểm tra các thuộc tính của user
        Predicate<User> isAdmin = user -> user.role.equals("admin");
        Function<User, String> getUsername = user -> user.username;
        Consumer<User> printUser = user -> System.out.println("tên người dùng: " + user.username );
        Supplier<User> createUser = () -> new User("new User", "Guest");

        //tạo một user mới
        User user1 = new User("chien", "admin");
        User user2 = new User("a", "user");
// gọi hàm
        System.out.println("chien co phai admin k? " + isAdmin.test(user1)); // kết quả  trả về ở đây là true
        System.out.println("a co phai admin k? " + isAdmin.test(user2));

        String name1 = getUsername.apply(user1);
        String name2 = getUsername.apply(user2);
        System.out.println("tên người dùng 1: " + name1);
        System.out.println("tên người dùng 2: " + name2);

        printUser.accept(user1);

        User user3 = createUser.get();
        System.out.println("tên người dùng mới: " + user3.username);
    }
}
