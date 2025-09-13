package util;

public class NameUtils {
    public static String normalizeFullName(String raw) {
        if (raw == null) return "";
        String s = raw.trim().replaceAll("\\s+", " ");
        if (s.isEmpty()) return s;

        String[] parts = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p.isEmpty()) continue;
            String first = p.substring(0, 1).toUpperCase();
            String rest = p.substring(1).toLowerCase();
            sb.append(first).append(rest).append(" ");
        }
        return sb.toString().trim();
    }
}
