package dev.snowdrop.mtool.model.analyze.match;

/**
 * A typed match returned by a scanner for a query, stored in {@link dev.snowdrop.mtool.model.analyze.Result#result()}.
 * <p>
 * The interface is sealed: a consumer (report, migration spec, ...) can switch over all the kinds of matches and the
 * compiler checks that none is forgotten. As the model is not a named module, the permitted records must be in this
 * package.
 * <p>
 * The matches are introduced one query at a time: the scanners not migrated yet still return a String.
 */
public sealed interface Match permits BuildToolMatch {

    /**
     * @return the match as one line of text, used by the text reports (CLI table, logs), e.g. {@code Maven:3.9.4}
     */
    String display();
}
