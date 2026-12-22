package dev.snowdrop.mtool.tests.project;

import dev.snowdrop.mtool.project.JavaSources;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JavaSourcesTest {

    @Test
    void stripCommentsRemovesCommentsKeepingStrings() {
        String source = """
                // Line comment
                String url = "http://example.com//test"; /* inline block */
                /* Multiline
                   block comment */
                String multiline = \"\"\"
                        // not a comment
                        /* also not a comment */
                        \"\"\";
                """;
        String stripped = JavaSources.stripComments(source);
        assertTrue(stripped.contains("http://example.com//test"));
        assertTrue(stripped.contains("// not a comment"));
        assertTrue(stripped.contains("/* also not a comment */"));
        assertTrue(!stripped.contains("Line comment"));
        assertTrue(!stripped.contains("inline block"));
        assertTrue(!stripped.contains("Multiline"));
    }

    @Test
    void blankCommentsPreservesLengthAndOffsets() {
        String source = """
                package com.example;
                // comment here
                /* block comment */
                public class Demo {
                    String str = "hello // not comment";
                }
                """;
        String blanked = JavaSources.blankComments(source);
        assertEquals(source.length(), blanked.length());
        assertTrue(blanked.contains("package com.example;"));
        assertTrue(blanked.contains("public class Demo {"));
        assertTrue(blanked.contains("\"hello // not comment\""));
        assertTrue(!blanked.contains("comment here"));
        assertTrue(!blanked.contains("block comment"));
    }

    @Test
    void maskLiteralsAndCommentsBlanksStringsAndComments() {
        String source = """
                package com.example;
                // line comment
                /* block comment */
                public class Demo {
                    String str = "@Service";
                    String textBlock = \"\"\"
                            @Autowired
                            \"\"\";
                    char c = 'a';
                }
                """;
        String masked = JavaSources.maskLiteralsAndComments(source);
        assertEquals(source.length(), masked.length());
        assertTrue(masked.contains("package com.example;"));
        assertTrue(masked.contains("public class Demo {"));
        assertTrue(!masked.contains("line comment"));
        assertTrue(!masked.contains("block comment"));
        assertTrue(!masked.contains("@Service"));
        assertTrue(!masked.contains("@Autowired"));
    }

    @Test
    void closingBraceFindsMatchingBrace() {
        String source = "class Foo { void bar() { return; } }";
        int openBrace = source.indexOf('{');
        int closeBrace = JavaSources.closingBrace(source, openBrace);
        assertEquals(source.length() - 1, closeBrace);
    }
}
