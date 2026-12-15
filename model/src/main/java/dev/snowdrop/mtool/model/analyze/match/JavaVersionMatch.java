package dev.snowdrop.mtool.model.analyze.match;

import java.util.Objects;

/**
 * Java version Match of the queries {@code find application.java.version} and {@code find pom.java.version}.
 *
 * @param version the Java level, e.g. "21" ("1.8" is reported as "8"), null when the build file does not declare it
 * @param location where it is declared within the build file, e.g. pom.xml:20
 * @param description how it is declared, e.g. "property maven.compiler.release=${java.version} → java.version=21", or
 *        why it is unknown, e.g. "not set (Maven default)"
 */
public record JavaVersionMatch(String version, Location location, String description) implements Match {

    static final String UNKNOWN_VERSION = "unknown";

    /**
     * The Java level without the "1." prefix of the old versions: "1.8" → "8", "1_8" → "8", "17" → "17".
     */
    public static String normalize(String version) {
        if (version == null) {
            return null;
        }
        String v = version.trim().replace('_', '.');
        return v.startsWith("1.") ? v.substring(2) : v;
    }

    /**
     * @return e.g. {@code 21 | pom.xml:20 | property maven.compiler.release=${java.version} → java.version=21}, or
     *         {@code unknown | pom.xml | not set (Maven default)}
     */
    @Override
    public String toString() {
        return String.format("%s | %s | %s", Objects.requireNonNullElse(version, UNKNOWN_VERSION), location,
                description);
    }
}
