package dev.snowdrop.mtool.project;

/**
 * Lightweight helpers for the text-based inspection of Java sources.
 */
public final class JavaSources {

    private JavaSources() {
    }

    /**
     * Removes line and block comments, keeping string, text block and character literals intact,
     * so that e.g. {@code "http://example.com"} is not truncated.
     */
    public static String stripComments(String source) {
        StringBuilder out = new StringBuilder(source.length());
        int i = 0;
        int length = source.length();
        while (i < length) {
            char c = source.charAt(i);
            char next = i + 1 < length ? source.charAt(i + 1) : '\0';
            if (c == '/' && next == '/') {
                while (i < length && source.charAt(i) != '\n') {
                    i++;
                }
            } else if (c == '/' && next == '*') {
                int end = source.indexOf("*/", i + 2);
                i = end < 0 ? length : end + 2;
                out.append(' ');
            } else if (source.startsWith("\"\"\"", i)) {
                int end = source.indexOf("\"\"\"", i + 3);
                int stop = end < 0 ? length : end + 3;
                out.append(source, i, stop);
                i = stop;
            } else if (c == '"' || c == '\'') {
                int stop = endOfLiteral(source, i, c);
                out.append(source, i, stop);
                i = stop;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }

    /**
     * Blanks line and block comments by replacing characters with spaces, preserving line breaks and offsets.
     */
    public static String blankComments(String source) {
        return scan(source, false);
    }

    /**
     * Blanks line and block comments as well as string/char literals, preserving line breaks and offsets.
     */
    public static String maskLiteralsAndComments(String source) {
        return scan(source, true);
    }

    /**
     * Scans source code and blanks comments (and optionally string/char literal contents).
     */
    public static String scan(String s, boolean maskLiterals) {
        char[] chars = s.toCharArray();
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            char next = i + 1 < n ? s.charAt(i + 1) : '\0';
            if (c == '/' && next == '/') {
                for (; i < n && s.charAt(i) != '\n'; i++) {
                    blank(chars, i);
                }
            } else if (c == '/' && next == '*') {
                int end = s.indexOf("*/", i + 2);
                end = end < 0 ? n : end + 2;
                for (; i < end; i++) {
                    blank(chars, i);
                }
            } else if (c == '"' && s.startsWith("\"\"\"", i)) {
                int end = s.indexOf("\"\"\"", i + 3);
                int close = end < 0 ? n : end;
                if (maskLiterals) {
                    for (int j = i + 3; j < close; j++) {
                        blank(chars, j);
                    }
                }
                i = end < 0 ? n : end + 3;
            } else if (c == '"' || c == '\'') {
                int j = i + 1;
                while (j < n && s.charAt(j) != c && s.charAt(j) != '\n') {
                    if (s.charAt(j) == '\\') {
                        j++;
                    }
                    j++;
                }
                if (maskLiterals) {
                    for (int k = i + 1; k < Math.min(j, n); k++) {
                        blank(chars, k);
                    }
                }
                i = j + 1;
            } else {
                i++;
            }
        }
        return new String(chars);
    }

    private static void blank(char[] chars, int i) {
        if (chars[i] != '\n' && chars[i] != '\r') {
            chars[i] = ' ';
        }
    }

    private static int endOfLiteral(String source, int start, char quote) {
        int i = start + 1;
        while (i < source.length()) {
            char c = source.charAt(i);
            if (c == '\\') {
                i += 2;
            } else if (c == quote || c == '\n') {
                return i + 1;
            } else {
                i++;
            }
        }
        return source.length();
    }

    /** Index of the brace closing the one at {@code openIndex}, or the end of the content. */
    public static int closingBrace(String content, int openIndex) {
        int depth = 0;
        for (int i = openIndex; i < content.length(); i++) {
            char c = content.charAt(i);
            if (c == '{') {
                depth++;
            } else if (c == '}' && --depth == 0) {
                return i;
            }
        }
        return content.length();
    }
}
