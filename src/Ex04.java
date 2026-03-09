import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

// Đổi tên class từ User thành Member để tránh lỗi trùng lặp
class Member {
    private String username;

    // Constructor không tham số
    public Member() {
        this.username = "Khach_Vo_Danh";
    }

    // Constructor có tham số
    public Member(String username) {
        this.username = username;
    }

    // Getter
    public String getUsername() {
        return username;
    }
}

public class Ex04 {
    public static void main(String[] args) {

        Supplier<Member> creator = Member::new;
        Member member1 = creator.get();

        List<Member> members = Arrays.asList(
                member1,
                new Member("Alice"),
                new Member("Bob")
        );

        System.out.println("Danh sách tên thành viên là:");

        members.stream()
                // Yêu cầu 1: Sửa thành Member::getUsername
                .map(Member::getUsername)

                // Yêu cầu 2: Vẫn giữ nguyên System.out::println
                .forEach(System.out::println);
    }
}