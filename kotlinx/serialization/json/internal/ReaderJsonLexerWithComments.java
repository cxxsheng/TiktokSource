package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class ReaderJsonLexerWithComments extends ReaderJsonLexer {
    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean canConsumeValue() {
        ensureHaveChars();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < getSource().length() && iSkipWhitespaces != -1) {
            return isValidValueStart(getSource().charAt(iSkipWhitespaces));
        }
        return false;
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte consumeNextToken() {
        ensureHaveChars();
        ArrayAsSequence source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < source.length() && iSkipWhitespaces != -1) {
            this.currentPosition = iSkipWhitespaces + 1;
            return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
        }
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte peekNextToken() {
        ensureHaveChars();
        ArrayAsSequence source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < source.length() && iSkipWhitespaces != -1) {
            this.currentPosition = iSkipWhitespaces;
            return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
        }
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public int skipWhitespaces() {
        int iPrefetchOrEof = this.currentPosition;
        while (true) {
            iPrefetchOrEof = prefetchOrEof(iPrefetchOrEof);
            if (iPrefetchOrEof == -1) {
                break;
            }
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || iPrefetchOrEof + 1 >= getSource().length()) {
                    break;
                }
                Pair<Integer, Boolean> pairHandleComment = handleComment(iPrefetchOrEof);
                iPrefetchOrEof = pairHandleComment.getFirst().intValue();
                if (!pairHandleComment.getSecond().booleanValue()) {
                    break;
                }
            } else {
                iPrefetchOrEof++;
            }
        }
        this.currentPosition = iPrefetchOrEof;
        return iPrefetchOrEof;
    }

    private final int prefetchWithinThreshold(int i) {
        if (getSource().length() - i > this.threshold) {
            return i;
        }
        this.currentPosition = i;
        ensureHaveChars();
        if (this.currentPosition == 0 && getSource().length() != 0) {
            return 0;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeNextToken(char c) {
        ensureHaveChars();
        ArrayAsSequence source = getSource();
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

    private final Pair<Integer, Boolean> handleComment(int i) {
        int i2 = i;
        int iPrefetchOrEof = i2 + 2;
        char cCharAt = getSource().charAt(i2 + 1);
        if (cCharAt != '/') {
            if (cCharAt == '*') {
                boolean z = false;
                while (i2 != -1) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) getSource(), "*/", iPrefetchOrEof, false, 4, (Object) null);
                    if (iIndexOf$default != -1) {
                        return TuplesKt.to(Integer.valueOf(iIndexOf$default + 2), Boolean.TRUE);
                    }
                    if (getSource().charAt(getSource().length() - 1) != '*') {
                        iPrefetchOrEof = prefetchOrEof(getSource().length());
                    } else {
                        iPrefetchOrEof = prefetchWithinThreshold(getSource().length() - 1);
                        if (z) {
                            break;
                        }
                        z = true;
                    }
                    i2 = iPrefetchOrEof;
                }
                this.currentPosition = getSource().length();
                AbstractJsonLexer.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return TuplesKt.to(Integer.valueOf(i2), Boolean.FALSE);
        }
        while (i2 != -1) {
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) getSource(), '\n', iPrefetchOrEof, false, 4, (Object) null);
            if (iIndexOf$default2 == -1) {
                iPrefetchOrEof = prefetchOrEof(getSource().length());
                i2 = iPrefetchOrEof;
            } else {
                return TuplesKt.to(Integer.valueOf(iIndexOf$default2 + 1), Boolean.TRUE);
            }
        }
        return TuplesKt.to(-1, Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderJsonLexerWithComments(InternalJsonReader reader, char[] buffer) {
        super(reader, buffer);
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
    }
}
