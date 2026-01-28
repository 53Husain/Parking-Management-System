import java.util.Scanner;

public class Login {

    public boolean adminLogin(Scanner sc) {
        System.out.print("Enter admin username: ");
        String user = sc.nextLine();

        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        return user.equals("admin") && pass.equals("admin123");
    }
}
