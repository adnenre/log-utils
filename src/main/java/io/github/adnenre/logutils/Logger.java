package io.github.adnenre.logutils;

/**
 * A simple console logger with ANSI colors and status tags.
 * <p>
 * All methods are static and print directly to {@code System.out} (or
 * {@code System.err} for errors).
 * Colors are enabled by default and can be disabled with
 * {@link #setColorEnabled(boolean)}.
 * </p>
 * <p>
 * Example usage:
 * </p>
 * 
 * <pre>
 * Logger.info("Application started");
 * Logger.success("Task completed");
 * Logger.warning("Low memory");
 * Logger.danger("Fatal error");
 * Logger.banner("My App");
 * Logger.separator(30, '-');
 * Logger.emptyLine();
 * Logger.plain("Plain text");
 * </pre>
 * 
 *
 * @author Adnen Rebaï
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Logger {

    // ANSI color codes
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String BLUE = "\u001B[34m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";

    private static boolean colorEnabled = true;

    private Logger() {
        // Prevent instantiation
    }

    /**
     * Enables or disables colored output.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.setColorEnabled(false); // disable colors
     * Logger.info("This will have no colors");
     * </pre>
     *
     * @param enabled true to enable colors (default), false to disable
     */
    public static void setColorEnabled(boolean enabled) {
        colorEnabled = enabled;
    }

    /**
     * Prints an info message with a blue {@code [INFO]} tag.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.info("Server started on port 8080");
     * </pre>
     *
     * @param message the message to log
     */
    public static void info(String message) {
        printTagged("INFO", message, BLUE);
    }

    /**
     * Prints a success message with a green {@code [SUCCESS]} tag.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.success("File uploaded successfully");
     * </pre>
     *
     * @param message the message to log
     */
    public static void success(String message) {
        printTagged("SUCCESS", message, GREEN);
    }

    /**
     * Prints a warning message with a yellow {@code [WARNING]} tag.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.warning("Disk usage is above 90%");
     * </pre>
     *
     * @param message the message to log
     */
    public static void warning(String message) {
        printTagged("WARNING", message, YELLOW);
    }

    /**
     * Prints an error/danger message with a red {@code [DANGER]} tag.
     * Output goes to {@code System.err} instead of {@code System.out}.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.danger("Database connection lost");
     * </pre>
     *
     * @param message the message to log
     */
    public static void danger(String message) {
        printTagged("DANGER", message, RED, true);
    }

    /**
     * Prints a plain message without any tag or color.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.plain("This is raw output");
     * </pre>
     *
     * @param message the message to print
     */
    public static void plain(String message) {
        System.out.println(message);
    }

    /**
     * Prints an empty line (line separator) to {@code System.out}.
     * Useful for adding visual spacing in console output.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.info("First message");
     * Logger.emptyLine();
     * Logger.info("Second message after a blank line");
     * </pre>
     */
    public static void emptyLine() {
        System.out.println();
    }

    /**
     * Prints a separator line made of a repeated character.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.separator(40, '-'); // prints 40 dashes
     * </pre>
     *
     * @param length the length of the separator
     * @param ch     the character to repeat
     */
    public static void separator(int length, char ch) {
        System.out.println(repeatChar(ch, length));
    }

    /**
     * Prints a banner with a title inside a box, using default width 50 and border
     * character '='.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.banner("My Application");
     * </pre>
     *
     * @param title the banner text
     */
    public static void banner(String title) {
        banner(title, 50, '=');
    }

    /**
     * Prints a banner with a title inside a box of specified width and border
     * character.
     * <p>
     * Example:
     * 
     * <pre>
     * Logger.banner("Welcome", 30, '*');
     * </pre>
     *
     * @param title      the banner text
     * @param width      total width of the box (minimum 4)
     * @param borderChar character used for the border
     */
    public static void banner(String title, int width, char borderChar) {
        if (width < 4)
            width = 4;
        String titleFormatted = " " + title + " ";
        if (titleFormatted.length() > width - 2) {
            titleFormatted = titleFormatted.substring(0, width - 2);
        }
        String horizontal = repeatChar(borderChar, width);
        String emptyLine = borderChar + repeatChar(' ', width - 2) + borderChar;
        String titleLine = borderChar + centerText(titleFormatted, width - 2) + borderChar;

        System.out.println(horizontal);
        System.out.println(emptyLine);
        System.out.println(titleLine);
        System.out.println(emptyLine);
        System.out.println(horizontal);
    }

    // ----- private helpers -----

    private static void printTagged(String tag, String message, String color) {
        printTagged(tag, message, color, false);
    }

    private static void printTagged(String tag, String message, String color, boolean isError) {
        String coloredTag = colorEnabled ? color + "[" + tag + "]" + RESET : "[" + tag + "]";
        String output = coloredTag + " " + message;
        if (isError) {
            System.err.println(output);
        } else {
            System.out.println(output);
        }
    }

    private static String repeatChar(char ch, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++)
            sb.append(ch);
        return sb.toString();
    }

    private static String centerText(String text, int width) {
        if (text.length() >= width)
            return text.substring(0, width);
        int padding = width - text.length();
        int left = padding / 2;
        int right = padding - left;
        return repeatChar(' ', left) + text + repeatChar(' ', right);
    }
}