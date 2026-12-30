public class LogLevels {
    public static String message(String logLine) {
        String m = logLine.substring(logLine.indexOf(':') + 1, logLine.length());
        return m.trim();
    }

    public static String logLevel(String logLine) {
        String level = logLine.substring(1, logLine.indexOf(']')).toLowerCase();
        return level;
    }

    public static String reformat(String logLine) {
        String m = LogLevels.message(logLine);
        String level = LogLevels.logLevel(logLine);
        return String.format("%s (%s)", m, level);
    }
}