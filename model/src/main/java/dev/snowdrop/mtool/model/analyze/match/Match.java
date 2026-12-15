package dev.snowdrop.mtool.model.analyze.match;

/**
 * A typed match returned by a scanner for a query, stored in {@link dev.snowdrop.mtool.model.analyze.Result#result()}.
 * <p>
 * The interface is sealed: a consumer (report, migration spec, ...) can switch over all the kinds of matches and the
 * compiler checks that none is forgotten.
 */
public sealed interface Match permits AnnotationMatch, BuildToolMatch, DependencyMatch, FileContentMatch, FrameworkMatch,
        JavaTypeMatch, JavaVersionMatch, RecipeMatch {

    /**
     * The value of a field which applies to the query but cannot be found, e.g. the version of a build tool without
     * wrapper. A field which does not apply to the query is null, and left out of the JSON.
     */
    String UNKNOWN = "unknown";

    /**
     * The match result as one line of text, used by example by the mtool client to display the results as ascii, HTML tables,
     * logs.
     * <p>
     * Each match must override it.
     * {@code toString()} of a record.
     */
    @Override
    String toString();
}
