import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class UserValidation {

    public static boolean validateEmail(String email) {
        if (email == null || email.isEmpty() || email.trim().isEmpty()) {
            return false;
        }

        String emailPattern = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);

        return matcher.matches();
    }

    public static boolean validateUsername(String username) {
        if (username == null || username.isEmpty() || username.trim().isEmpty()) {
            return false;
        }

        String usernamePattern = "^[a-zA-Z0-9_]{3,20}$";
        Pattern pattern = Pattern.compile(usernamePattern);
        Matcher matcher = pattern.matcher(username);

        return matcher.matches();
    }

    public static boolean validatePhoneNumber(String phone) {
        if (phone == null || phone.isEmpty() || phone.trim().isEmpty()) {
            return false;
        }

        String phoneClean = phone.replaceAll("[^0-9]", "");

        if (phoneClean.length() == 11) {
            return phoneClean.startsWith("010") ||
                    phoneClean.startsWith("011") ||
                    phoneClean.startsWith("012") ||
                    phoneClean.startsWith("015");
        } else if (phoneClean.length() == 12) {
            return phoneClean.startsWith("2010") ||
                    phoneClean.startsWith("2011") ||
                    phoneClean.startsWith("2012") ||
                    phoneClean.startsWith("2015");
        }

        return false;
    }

    public static boolean validateNationalId(String nationalId) {
        if (nationalId == null || nationalId.isEmpty() || nationalId.trim().isEmpty()) {
            return false;
        }

        if (!nationalId.matches("^\\d{14}$")) {
            return false;
        }

        char century = nationalId.charAt(0);
        String year = nationalId.substring(1, 3);
        String month = nationalId.substring(3, 5);
        String day = nationalId.substring(5, 7);
        String governorate = nationalId.substring(7, 9);

        if (century != '2' && century != '3') {
            return false;
        }

        int monthInt = Integer.parseInt(month);
        if (monthInt < 1 || monthInt > 12) {
            return false;
        }

        int dayInt = Integer.parseInt(day);
        if (dayInt < 1 || dayInt > 31) {
            return false;
        }

        int govInt = Integer.parseInt(governorate);
        if (govInt < 1 || govInt > 88) {
            return false;
        }

        return true;
    }
}