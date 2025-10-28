package server;

public class AuthManager {

    // Very simple authentication (hardcoded for now)
    public static boolean login(String username, String password) {
        // Example: only allow user "admin" with password "password123"
        if ("admin".equals(username) && "password123".equals(password)) {
            return true;
        }
        return false;
    }
}
