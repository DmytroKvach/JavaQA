package lpr;

import java.util.regex.Pattern;

public class LprTasks {
    private static final Pattern USERNAME = Pattern.compile("[A-Za-z][A-Za-z0-9_]{2,19}");

    /** Accepts 3–20 ASCII letters, digits or underscores, starting with a letter. */
    public static boolean isValidUsername(String username) {
        return username != null && USERNAME.matcher(username).matches();
    }
}
