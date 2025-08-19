package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class StringJsonLexerWithComments extends StringJsonLexer {
    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean canConsumeValue() {
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < getSource().length() && iSkipWhitespaces != -1) {
            return isValidValueStart(getSource().charAt(iSkipWhitespaces));
        }
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte peekNextToken() {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < source.length() && iSkipWhitespaces != -1) {
            this.currentPosition = iSkipWhitespaces;
            return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
        }
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte consumeNextToken() {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < source.length() && iSkipWhitespaces != -1) {
            this.currentPosition = iSkipWhitespaces + 1;
            return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
        }
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public int skipWhitespaces() {
        int i;
        int iIndexOf$default = this.currentPosition;
        if (iIndexOf$default == -1) {
            return iIndexOf$default;
        }
        String source = getSource();
        while (iIndexOf$default < source.length()) {
            char cCharAt = source.charAt(iIndexOf$default);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == '/' && (i = iIndexOf$default + 1) < source.length()) {
                    char cCharAt2 = source.charAt(i);
                    if (cCharAt2 == '/') {
                        iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) source, '\n', iIndexOf$default + 2, false, 4, (Object) null);
                        if (iIndexOf$default == -1) {
                            iIndexOf$default = source.length();
                        }
                    } else {
                        if (cCharAt2 != '*') {
                            break;
                        }
                        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) source, "*/", iIndexOf$default + 2, false, 4, (Object) null);
                        if (iIndexOf$default2 != -1) {
                            iIndexOf$default = iIndexOf$default2 + 2;
                        } else {
                            this.currentPosition = source.length();
                            AbstractJsonLexer.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    }
                } else {
                    break;
                }
            }
            iIndexOf$default++;
        }
        this.currentPosition = iIndexOf$default;
        return iIndexOf$default;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringJsonLexerWithComments(String source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeNextToken(char c) {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            this.currentPosition = -1;
            unexpectedToken(c);
        }
        char cCharAt = source.charAt(iSkipWhitespaces);
        this.currentPosition = iSkipWhitespaces + 1;
        if (cCharAt == c) {
            return;
        }
        unexpectedToken(c);
    }
}
