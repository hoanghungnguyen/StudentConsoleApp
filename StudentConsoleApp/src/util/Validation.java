package util;

import java.time.LocalDate;
import java.time.Period;

public class Validation {
    public static boolean isValidMajor(String major) {
        return "CNTT".equalsIgnoreCase(major) || "KTPM".equalsIgnoreCase(major);
    }

    public static boolean isValidGpa(double gpa) {
        return gpa >= 0.0 && gpa <= 10.0;
    }

    public static boolean isValidDob(LocalDate dob) {
        if (dob == null) return false;
        LocalDate today = LocalDate.now();
        if (dob.isAfter(today)) return false;
        int age = Period.between(dob, today).getYears();
        return age >= 15 && age <= 110;
    }

    public static boolean isValidIdForMajor(String id, String major) {
        if (id == null || id.length() != 10 || !id.matches("\\d{10}")) return false;
        if ("CNTT".equalsIgnoreCase(major)) {
            return id.startsWith("455105");
        } else if ("KTPM".equalsIgnoreCase(major)) {
            return id.startsWith("455109");
        }
        return false;
    }
}
