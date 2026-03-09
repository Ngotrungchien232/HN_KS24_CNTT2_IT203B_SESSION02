// khai báo một interdace theo đề bài yêu cầu
@FunctionalInterface
interface PasswordValidator {
    boolean isValid(String password);
}

public class Ex02 {
    public static void main(String[] args) {
        // dùng lamda rút gọn tối đa
        PasswordValidator validator = password -> password.length() >= 8;

        // run test
        String pass1 = "12345678";
        String pass2 = "helloword";

        // call function
        System.out.println(pass1 + validator.isValid(pass1));
        System.out.println(pass2 + validator.isValid(pass2));
    }
}
