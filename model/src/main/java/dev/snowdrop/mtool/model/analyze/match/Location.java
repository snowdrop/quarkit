package dev.snowdrop.mtool.model.analyze.match;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Where a match is found in a file.
 *
 * @param file the file, relative to the application
 * @param start the start position of the match, null when the scanner only knows the file
 * @param end the end position of the match, null when the scanner does not know it
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Location(String file, Position start, Position end) {

    public Location {
        Objects.requireNonNull(file, "file");
        if (start == null && end != null) {
            throw new IllegalArgumentException("An end without start: " + end);
        }
    }

    public static Location of(String file) {
        return new Location(file, null, null);
    }

    public static Location of(String file, int line) {
        return new Location(file, new Position(line, null), null);
    }

    public static Location of(String file, int line, int column) {
        return new Location(file, new Position(line, column), null);
    }

    /**
     * @return The file where the match found and optionally the position: line and column
     */
    @Override
    public String toString() {
        return start == null ? file : file + ":" + start;
    }
}
