//  Interface thứ nhất
interface UserActions {
    default void logActivity(String activity) {
        System.out.println("Ghi log kiểu User: " + activity);
    }
}

//  Interface
interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Ghi log kiểu Admin: " + activity);
    }
}

//  Class thực thi cả 2 Interface
class SuperAdmin implements UserActions, AdminActions {

    // dùng de giai quyets xung dot
    @Override
    public void logActivity(String activity) {

        // CÁCH 1: Tự viết logic riêng, không xài của ai cả
         System.out.println("SuperAdmin tự ghi log: " + activity);

        UserActions.super.logActivity(activity);
    }
}

public class Ex05 {
    public static void main(String[] args) {
        System.out.println("--- BẮT ĐẦU TEST DIAMOND PROBLEM ---");

        // Tạo đối tượng superadmin
        SuperAdmin superadmin = new SuperAdmin();

        // Thực hiện ghi log
        superadmin.logActivity("Đã xóa tài khoản vi phạm");
    }
}