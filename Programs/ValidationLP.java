public class ValidationLP {

    // Check if text is empty
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Check Society Code (must not be empty and min length 3)
    public static boolean isValidSocietyCode(String code) {
        if (isEmpty(code)) return false;
        return code.length() >= 3;
    }

    // Check Year (must be number and 4 digits)
    public static boolean isValidYear(String year) {
        if (isEmpty(year)) return false;

        try {
            int y = Integer.parseInt(year);
            return year.length() == 4 && y > 2000 && y < 2100;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Check Username (min 3 chars)
    public static boolean isValidUsername(String username) {
        if (isEmpty(username)) return false;
        return username.length() >= 3;
    }

    // Check Password (min 4 chars)
    public static boolean isValidPassword(String password) {
        if (isEmpty(password)) return false;
        return password.length() >= 4;
    }

    
}