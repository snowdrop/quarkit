package dev.snowdrop.mtool.model.analyze.match;

/**
 * Match of the query {@code find pom.dependency is (gavs='org.springframework.boot:spring-boot-starter-web')} (or
 * {@code find all pom.dependency}): a dependency, or the parent, declared in a pom.xml.
 *
 * @param groupId the groupId
 * @param artifactId the artifactId
 * @param location the pom.xml, relative to the application, the start and the end (exclusive) of the
 *        {@code <dependency>} (or {@code <parent>}) element
 */
public record DependencyMatch(String groupId, String artifactId, Location location) implements Match {

    /**
     * @return e.g. {@code pom.xml:12:5 | org.springframework.boot:spring-boot-starter-web}
     */
    @Override
    public String toString() {
        return location + " | " + groupId + ":" + artifactId;
    }
}
