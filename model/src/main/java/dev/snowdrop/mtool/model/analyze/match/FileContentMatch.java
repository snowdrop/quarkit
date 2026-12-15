package dev.snowdrop.mtool.model.analyze.match;

/**
 * Match of a regular expression searched in the content of files, e.g. the query {@code find properties.key is
 * 'spring.datasource.*'} of the file-search scanner.
 * <p>
 * Everything is in the location: the file relative to the application, the start and the end (exclusive) of the text
 * matched, the text matched (the first group of the regular expression when it has one, e.g. "spring.datasource.url",
 * otherwise the whole match) and the line containing it.
 *
 * @param location where the match is and what was matched
 */
public record FileContentMatch(Location location) implements Match {

    /**
     * @return e.g. {@code src/main/resources/application.properties:5:1 | spring.datasource.url=jdbc:mysql://...}
     */
    @Override
    public String toString() {
        return location + " | " + location.lineContent();
    }
}
