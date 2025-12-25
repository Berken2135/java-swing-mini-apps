import java.util.Scanner;

public class LoginForm {
    public static void main(String[] args) {
        // Scanner nesnesi kullanıcıdan giriş almak için kullanılır
        Scanner scanner = new Scanner(System.in);

        // Kullanıcı adı ve şifre bilgileri istenir
        System.out.print("Kullanıcı Adı: ");
        String username = scanner.nextLine();

        System.out.print("Şifre: ");
        String password = scanner.nextLine();

        // Doğrulama işlemi
        if (username.equals("admin") && password.equals("1234")) {
            System.out.println("Başarılı giriş! Hoş geldiniz.");
        } else {
            System.out.println("Hatalı kullanıcı adı veya şifre. Tekrar deneyin.");
        }

        // Scanner kaynağı kapatılır
        scanner.close();
    }
}
