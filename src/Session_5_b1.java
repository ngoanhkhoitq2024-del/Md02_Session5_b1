import java.util.Scanner;

public class Session_5_b1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String regex = "[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}";

        String emailStr;
        do {
            System.out.print("Nhập email: ");
            String email = scanner.nextLine();
            emailStr = email.trim();

            if (!emailStr.matches(regex))
                System.out.println("Email không hợp lệ");
        } while (!emailStr.matches(regex));
        System.out.println("Email hợp lệ");
    }
}
