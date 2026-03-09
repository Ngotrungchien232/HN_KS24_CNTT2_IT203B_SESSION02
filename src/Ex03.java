// Đánh dấu đây là Functional Interface (Vì chỉ có 1 hàm trừu tượng)
@FunctionalInterface
public interface Ex03 {

    // Tạo phương thức trừu tượng getPassword()
    String getPassword();

    //  Tạo phương thức mặc định isAuthenticated()
    default boolean isAuthenticated() {
        String pass = getPassword();
        // Kiểm tra: pass phải khác null VÀ không bị rỗng
        return pass != null && !pass.isEmpty();
    }

    //  Tạo phương thức tĩnh encrypt() để mã hóa
    static String encrypt(String rawPassword) {
        // Mô phỏng mã hóa bằng cách gắn thêm đuôi chữ vào mật khẩu gốc
        return rawPassword + "_da_ma_hoa";
    }
}

