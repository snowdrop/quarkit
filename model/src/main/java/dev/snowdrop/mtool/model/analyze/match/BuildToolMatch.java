package dev.snowdrop.mtool.model.analyze.match;

import java.util.Objects;

import dev.snowdrop.mtool.model.application.BuildTool;

/**
 * Match of the query {@code find application.buildtool}.
 *
 * @param type the build tool
 * @param version the version of the build tool, from the wrapper of the project. Null when the project has no wrapper
 *        or the wrapper does not declare it
 */
public record BuildToolMatch(BuildTool.Type type, String version) implements Match {

    static final String UNKNOWN_VERSION = "unknown";

    public BuildToolMatch {
        Objects.requireNonNull(type, "type");
    }

    public static BuildToolMatch of(BuildTool buildTool) {
        return new BuildToolMatch(buildTool.type(), buildTool.version());
    }

    @Override
    public String display() {
        return type + ":" + Objects.requireNonNullElse(version, UNKNOWN_VERSION);
    }
}
