package vn.edu.utc.config;

import io.github.cdimascio.dotenv.Dotenv;

public final class TestConfig {
    private static final Dotenv ENV = Dotenv.configure().ignoreIfMissing().load();

    private TestConfig() { }

    public static String username() { return ENV.get("UTC_USER", ""); }
    public static String password() { return ENV.get("UTC_PASS", ""); }
    public static boolean hasCredentials() {
        return !username().isBlank() && !password().isBlank();
    }
}
