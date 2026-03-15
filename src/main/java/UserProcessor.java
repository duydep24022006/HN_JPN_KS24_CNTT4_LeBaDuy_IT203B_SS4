import java.util.regex.Pattern;

public class UserProcessor {
    private static final Pattern EMAIL_PATTERN= Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    public String processEmail(String email){
        if (email==null||!EMAIL_PATTERN.matcher(email).matches()){
            throw new IllegalArgumentException("Invalid email format");
        }
        return email.toLowerCase();
    }

}
