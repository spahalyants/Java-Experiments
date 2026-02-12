import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PassEncoder {
    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "mySecret123";
        String hashed = encoder.encode(rawPassword);

        System.out.println("Hashed: " + hashed);
        System.out.println("Matches: " + encoder.matches(rawPassword, hashed));
        System.out.println("Matches wrong: " + encoder.matches("wrongPassword", hashed));
    }
}

