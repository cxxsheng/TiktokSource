package io.noties.markwon.html.jsoup.parser;

/* loaded from: classes47.dex */
public abstract class Token {
    public final TokenType LIZ;

    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    public abstract Token LIZ();

    public Token(TokenType tokenType) {
        this.LIZ = tokenType;
    }

    public static void LIZIZ(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }
}
