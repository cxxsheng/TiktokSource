package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public abstract class AbstractJsonLexer {
    public int currentPosition;
    public String peekedString;
    public final JsonPath path = new JsonPath();
    public StringBuilder escapedString = new StringBuilder();

    public abstract boolean canConsumeValue();

    public abstract String consumeKeyString();

    public abstract byte consumeNextToken();

    public abstract void consumeNextToken(char c);

    public final void discardPeeked() {
        this.peekedString = null;
    }

    public void ensureHaveChars() {
    }

    public abstract CharSequence getSource();

    public final boolean isValidValueStart(char c) {
        return (c == '}' || c == ']' || c == ':' || c == ',') ? false : true;
    }

    public final boolean isWs(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }

    public abstract String peekLeadingMatchingValue(String str, boolean z);

    public abstract int prefetchOrEof(int i);

    public abstract int skipWhitespaces();

    public final StringBuilder getEscapedString() {
        return this.escapedString;
    }

    private final String takePeeked() {
        String str = this.peekedString;
        Intrinsics.checkNotNull(str);
        this.peekedString = null;
        return str;
    }

    public final boolean consumeBoolean() {
        return consumeBoolean(skipWhitespaces());
    }

    public final String consumeString() {
        if (this.peekedString != null) {
            return takePeeked();
        }
        return consumeKeyString();
    }

    public final boolean isNotEof() {
        if (peekNextToken() != 10) {
            return true;
        }
        return false;
    }

    private final boolean wasUnquotedString() {
        if (getSource().charAt(this.currentPosition - 1) != '\"') {
            return true;
        }
        return false;
    }

    public final String consumeStringLenientNotNull() {
        String strConsumeStringLenient = consumeStringLenient();
        if (Intrinsics.areEqual(strConsumeStringLenient, "null") && wasUnquotedString()) {
            fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return strConsumeStringLenient;
    }

    public final void expectEof() {
        if (consumeNextToken() == 10) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected EOF after parsing, but had ");
        sb.append(getSource().charAt(this.currentPosition - 1));
        sb.append(" instead");
        fail$default(this, StringBuilderCache.release(sb), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public byte peekNextToken() {
        CharSequence source = getSource();
        int i = this.currentPosition;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof != -1) {
                char cCharAt = source.charAt(iPrefetchOrEof);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.currentPosition = iPrefetchOrEof;
                    return AbstractJsonLexerKt.charToTokenClass(cCharAt);
                }
                i = iPrefetchOrEof + 1;
            } else {
                this.currentPosition = iPrefetchOrEof;
                return (byte) 10;
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonReader(source='");
        sb.append((Object) getSource());
        sb.append("', currentPosition=");
        sb.append(this.currentPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean tryConsumeComma() {
        int iSkipWhitespaces = skipWhitespaces();
        CharSequence source = getSource();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1 || source.charAt(iSkipWhitespaces) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    public final boolean consumeBooleanLenient() {
        boolean z;
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces != getSource().length()) {
            if (getSource().charAt(iSkipWhitespaces) == '\"') {
                iSkipWhitespaces++;
                z = true;
            } else {
                z = false;
            }
            boolean zConsumeBoolean = consumeBoolean(iSkipWhitespaces);
            if (z) {
                if (this.currentPosition != getSource().length()) {
                    if (getSource().charAt(this.currentPosition) == '\"') {
                        this.currentPosition++;
                    } else {
                        fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    fail$default(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return zConsumeBoolean;
        }
        fail$default(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String consumeStringLenient() {
        String strDecodedString;
        if (this.peekedString != null) {
            return takePeeked();
        }
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces < getSource().length() && iSkipWhitespaces != -1) {
            byte bCharToTokenClass = AbstractJsonLexerKt.charToTokenClass(getSource().charAt(iSkipWhitespaces));
            if (bCharToTokenClass == 1) {
                return consumeString();
            }
            if (bCharToTokenClass == 0) {
                boolean z = false;
                while (AbstractJsonLexerKt.charToTokenClass(getSource().charAt(iSkipWhitespaces)) == 0) {
                    iSkipWhitespaces++;
                    if (iSkipWhitespaces >= getSource().length()) {
                        appendRange(this.currentPosition, iSkipWhitespaces);
                        int iPrefetchOrEof = prefetchOrEof(iSkipWhitespaces);
                        if (iPrefetchOrEof == -1) {
                            this.currentPosition = iSkipWhitespaces;
                            return decodedString(0, 0);
                        }
                        iSkipWhitespaces = iPrefetchOrEof;
                        z = true;
                    }
                }
                if (!z) {
                    strDecodedString = substring(this.currentPosition, iSkipWhitespaces);
                } else {
                    strDecodedString = decodedString(this.currentPosition, iSkipWhitespaces);
                }
                this.currentPosition = iSkipWhitespaces;
                return strDecodedString;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected beginning of the string, but got ");
            sb.append(getSource().charAt(iSkipWhitespaces));
            fail$default(this, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        fail$default(this, "EOF", iSkipWhitespaces, null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0101, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("Unexpected symbol '");
        r2.append(r11);
        r2.append("' in numeric literal");
        fail$default(r17, com.bytedance.memoryx.StringBuilderCache.release(r2), 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0123, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0124, code lost:
    
        if (r3 == r4) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0126, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0127, code lost:
    
        if (r4 == r3) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0129, code lost:
    
        if (r12 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012d, code lost:
    
        if (r4 == (r3 - 1)) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012f, code lost:
    
        if (r16 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0131, code lost:
    
        if (r2 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013d, code lost:
    
        if (getSource().charAt(r3) != '\"') goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013f, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0141, code lost:
    
        r17.currentPosition = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0143, code lost:
    
        if (r13 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0145, code lost:
    
        r3 = r5 * consumeNumericLiteral$calculateExponent(r7, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014f, code lost:
    
        if (r3 > 9.223372036854776E18d) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0155, code lost:
    
        if (r3 < (-9.223372036854776E18d)) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015d, code lost:
    
        if (java.lang.Math.floor(r3) != r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015f, code lost:
    
        r5 = (long) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0160, code lost:
    
        if (r12 != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0166, code lost:
    
        if (r5 == Long.MIN_VALUE) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0169, code lost:
    
        return -r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x016a, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016c, code lost:
    
        fail$default(r17, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017b, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x017c, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("Can't convert ");
        r2.append(r3);
        r2.append(" to Long");
        fail$default(r17, com.bytedance.memoryx.StringBuilderCache.release(r2), 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019e, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019f, code lost:
    
        fail$default(r17, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01af, code lost:
    
        fail$default(r17, "Expected closing quotation mark", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01be, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bf, code lost:
    
        fail$default(r17, "EOF", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ce, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01cf, code lost:
    
        fail$default(r17, "Expected numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01de, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124 A[EDGE_INSN: B:105:0x0124->B:58:0x0124 BREAK  A[LOOP:0: B:12:0x003a->B:23:0x005d, LOOP_LABEL: LOOP:0: B:12:0x003a->B:23:0x005d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long consumeNumericLiteral() {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.AbstractJsonLexer.consumeNumericLiteral():long");
    }

    public final void setEscapedString(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<set-?>");
        this.escapedString = sb;
    }

    private final <T> T withPositionRollback(Function0<? extends T> function0) {
        int i = this.currentPosition;
        try {
            return function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            this.currentPosition = i;
            InlineMarker.finallyEnd(1);
        }
    }

    public final byte consumeNextToken(byte b) {
        byte bConsumeNextToken = consumeNextToken();
        if (bConsumeNextToken == b) {
            return bConsumeNextToken;
        }
        fail$kotlinx_serialization_json$default(this, b, false, 2, null);
        throw new KotlinNothingValueException();
    }

    public final String peekString(boolean z) {
        String strConsumeString;
        byte bPeekNextToken = peekNextToken();
        if (z) {
            if (bPeekNextToken != 1 && bPeekNextToken != 0) {
                return null;
            }
            strConsumeString = consumeStringLenient();
        } else {
            if (bPeekNextToken != 1) {
                return null;
            }
            strConsumeString = consumeString();
        }
        this.peekedString = strConsumeString;
        return strConsumeString;
    }

    public final void failOnUnknownKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) substring(0, this.currentPosition), key, 0, false, 6, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Encountered an unknown key '");
        sb.append(key);
        sb.append('\'');
        fail(StringBuilderCache.release(sb), iLastIndexOf$default, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public final void unexpectedToken(char c) {
        int i = this.currentPosition;
        if (i > 0 && c == '\"') {
            try {
                this.currentPosition = i - 1;
                String strConsumeStringLenient = consumeStringLenient();
                this.currentPosition = i;
                if (Intrinsics.areEqual(strConsumeStringLenient, "null")) {
                    fail("Expected string literal but 'null' literal was found", this.currentPosition - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th) {
                this.currentPosition = i;
                throw th;
            }
        }
        fail$kotlinx_serialization_json$default(this, AbstractJsonLexerKt.charToTokenClass(c), false, 2, null);
        throw new KotlinNothingValueException();
    }

    private final int appendEsc(int i) {
        int iPrefetchOrEof = prefetchOrEof(i);
        if (iPrefetchOrEof != -1) {
            int i2 = iPrefetchOrEof + 1;
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt == 'u') {
                return appendHex(getSource(), i2);
            }
            char cEscapeToChar = AbstractJsonLexerKt.escapeToChar(cCharAt);
            if (cEscapeToChar != 0) {
                this.escapedString.append(cEscapeToChar);
                return i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid escaped char '");
            sb.append(cCharAt);
            sb.append('\'');
            fail$default(this, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean consumeBoolean(int i) {
        int iPrefetchOrEof = prefetchOrEof(i);
        if (iPrefetchOrEof < getSource().length() && iPrefetchOrEof != -1) {
            int i2 = iPrefetchOrEof + 1;
            int iCharAt = getSource().charAt(iPrefetchOrEof) | ' ';
            if (iCharAt != 102) {
                if (iCharAt == 116) {
                    consumeBooleanLiteral("rue", i2);
                    return true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected valid boolean literal prefix, but had '");
                sb.append(consumeStringLenient());
                sb.append('\'');
                fail$default(this, StringBuilderCache.release(sb), 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            consumeBooleanLiteral("alse", i2);
            return false;
        }
        fail$default(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean tryConsumeNull(boolean z) {
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        int length = getSource().length() - iPrefetchOrEof;
        if (length < 4 || iPrefetchOrEof == -1) {
            return false;
        }
        int i = 0;
        while ("null".charAt(i) == getSource().charAt(iPrefetchOrEof + i)) {
            i++;
            if (i >= 4) {
                if (length > 4 && AbstractJsonLexerKt.charToTokenClass(getSource().charAt(iPrefetchOrEof + 4)) == 0) {
                    return false;
                }
                if (z) {
                    this.currentPosition = iPrefetchOrEof + 4;
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public final void skipElement(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte bPeekNextToken = peekNextToken();
        if (bPeekNextToken != 8 && bPeekNextToken != 6) {
            consumeStringLenient();
            return;
        }
        while (true) {
            byte bPeekNextToken2 = peekNextToken();
            if (bPeekNextToken2 == 1) {
                if (z) {
                    consumeStringLenient();
                } else {
                    consumeKeyString();
                }
            } else {
                if (bPeekNextToken2 != 8 && bPeekNextToken2 != 6) {
                    if (bPeekNextToken2 == 9) {
                        if (((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).byteValue() == 8) {
                            CollectionsKt__MutableCollectionsKt.removeLast(arrayList);
                        } else {
                            int i = this.currentPosition;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("found ] instead of } at path: ");
                            sb.append(this.path);
                            throw JsonExceptionsKt.JsonDecodingException(i, StringBuilderCache.release(sb), getSource());
                        }
                    } else if (bPeekNextToken2 == 7) {
                        if (((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).byteValue() == 6) {
                            CollectionsKt__MutableCollectionsKt.removeLast(arrayList);
                        } else {
                            int i2 = this.currentPosition;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("found } instead of ] at path: ");
                            sb2.append(this.path);
                            throw JsonExceptionsKt.JsonDecodingException(i2, StringBuilderCache.release(sb2), getSource());
                        }
                    } else if (bPeekNextToken2 == 10) {
                        fail$default(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    arrayList.add(Byte.valueOf(bPeekNextToken2));
                }
                consumeNextToken();
                if (arrayList.size() == 0) {
                    return;
                }
            }
        }
    }

    private final int appendEscape(int i, int i2) {
        appendRange(i, i2);
        return appendEsc(i2 + 1);
    }

    public void appendRange(int i, int i2) {
        this.escapedString.append(getSource(), i, i2);
    }

    public int indexOf(char c, int i) {
        return StringsKt__StringsKt.indexOf$default(getSource(), c, i, false, 4, (Object) null);
    }

    public String substring(int i, int i2) {
        return getSource().subSequence(i, i2).toString();
    }

    public static final double consumeNumericLiteral$calculateExponent(long j, boolean z) {
        if (!z) {
            return Math.pow(10.0d, -j);
        }
        if (z) {
            return Math.pow(10.0d, j);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String decodedString(int i, int i2) {
        appendRange(i, i2);
        String string = this.escapedString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.escapedString.setLength(0);
        return string;
    }

    private final boolean insideString(boolean z, char c) {
        if (z) {
            if (AbstractJsonLexerKt.charToTokenClass(c) == 0) {
                return true;
            }
            return false;
        }
        if (c != '\"') {
            return true;
        }
        return false;
    }

    private final int appendHex(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.currentPosition = i;
            ensureHaveChars();
            if (this.currentPosition + 4 < charSequence.length()) {
                return appendHex(charSequence, this.currentPosition);
            }
            fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        this.escapedString.append((char) ((fromHexChar(charSequence, i) << 12) + (fromHexChar(charSequence, i + 1) << 8) + (fromHexChar(charSequence, i + 2) << 4) + fromHexChar(charSequence, i + 3)));
        return i2;
    }

    private final void consumeBooleanLiteral(String str, int i) {
        if (getSource().length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (getSource().charAt(i + i2) | ' ')) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expected valid boolean literal prefix, but had '");
                    sb.append(consumeStringLenient());
                    sb.append('\'');
                    fail$default(this, StringBuilderCache.release(sb), 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            this.currentPosition = i + str.length();
            return;
        }
        fail$default(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r2 < 'g') goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        return (r2 - r1) + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0020, code lost:
    
        if (r2 < 'G') goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int fromHexChar(java.lang.CharSequence r7, int r8) {
        /*
            r6 = this;
            char r2 = r7.charAt(r8)
            r1 = 48
            if (r1 > r2) goto L23
            r0 = 58
            if (r2 >= r0) goto Le
            int r2 = r2 - r1
            return r2
        Le:
            r1 = 97
            if (r1 > r2) goto L1a
            r0 = 103(0x67, float:1.44E-43)
            if (r2 >= r0) goto L23
        L16:
            int r2 = r2 - r1
            int r2 = r2 + 10
            return r2
        L1a:
            r1 = 65
            if (r1 > r2) goto L23
            r0 = 71
            if (r2 >= r0) goto L23
            goto L16
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid toHexChar char '"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "' in unicode escape"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 0
            r3 = 0
            r4 = 6
            r0 = r6
            r5 = r3
            fail$default(r0, r1, r2, r3, r4, r5)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.AbstractJsonLexer.fromHexChar(java.lang.CharSequence, int):int");
    }

    public void consumeStringChunked(boolean z, Function1<? super String, Unit> consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        byte bPeekNextToken = peekNextToken();
        if (z && bPeekNextToken != 0) {
            return;
        }
        if (!z) {
            consumeNextToken('\"');
        }
        int iPrefetchOrEof = this.currentPosition;
        char cCharAt = getSource().charAt(iPrefetchOrEof);
        boolean z2 = false;
        int iPrefetchOrEof2 = iPrefetchOrEof;
        while (insideString(z, cCharAt)) {
            if (!z && cCharAt == '\\') {
                iPrefetchOrEof2 = prefetchOrEof(appendEscape(iPrefetchOrEof, iPrefetchOrEof2));
                z2 = true;
                iPrefetchOrEof = iPrefetchOrEof2;
            } else {
                iPrefetchOrEof2++;
            }
            if (iPrefetchOrEof2 >= getSource().length()) {
                writeRange(iPrefetchOrEof, iPrefetchOrEof2, z2, consumeChunk);
                iPrefetchOrEof = prefetchOrEof(iPrefetchOrEof2);
                if (iPrefetchOrEof != -1) {
                    z2 = false;
                    iPrefetchOrEof2 = iPrefetchOrEof;
                } else {
                    fail$default(this, "EOF", iPrefetchOrEof, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
            cCharAt = getSource().charAt(iPrefetchOrEof2);
        }
        writeRange(iPrefetchOrEof, iPrefetchOrEof2, z2, consumeChunk);
        this.currentPosition = iPrefetchOrEof2;
        if (!z) {
            consumeNextToken('\"');
        }
    }

    public final Void fail$kotlinx_serialization_json(byte b, boolean z) {
        int i;
        String strValueOf;
        String str = AbstractJsonLexerKt.tokenDescription(b);
        if (z) {
            i = this.currentPosition - 1;
        } else {
            i = this.currentPosition;
        }
        if (this.currentPosition != getSource().length() && i >= 0) {
            strValueOf = String.valueOf(getSource().charAt(i));
        } else {
            strValueOf = "EOF";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ");
        sb.append(str);
        sb.append(", but had '");
        sb.append(strValueOf);
        sb.append("' instead");
        fail$default(this, StringBuilderCache.release(sb), i, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final void require$kotlinx_serialization_json(boolean z, int i, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (z) {
            return;
        }
        fail$default(this, message.invoke(), i, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String consumeString(CharSequence source, int i, int i2) {
        String strDecodedString;
        int iPrefetchOrEof = i;
        Intrinsics.checkNotNullParameter(source, "source");
        char cCharAt = source.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                iPrefetchOrEof = prefetchOrEof(appendEscape(iPrefetchOrEof, i2));
                if (iPrefetchOrEof == -1) {
                    fail$default(this, "Unexpected EOF", iPrefetchOrEof, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                i2++;
                if (i2 >= source.length()) {
                    appendRange(iPrefetchOrEof, i2);
                    iPrefetchOrEof = prefetchOrEof(i2);
                    if (iPrefetchOrEof == -1) {
                        fail$default(this, "Unexpected EOF", iPrefetchOrEof, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                    cCharAt = source.charAt(i2);
                }
            }
            z = true;
            i2 = iPrefetchOrEof;
            cCharAt = source.charAt(i2);
        }
        if (!z) {
            strDecodedString = substring(iPrefetchOrEof, i2);
        } else {
            strDecodedString = decodedString(iPrefetchOrEof, i2);
        }
        this.currentPosition = i2 + 1;
        return strDecodedString;
    }

    public final Void fail(String message, int i, String hint) {
        String strRelease;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (hint.length() == 0) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\n');
            sb.append(hint);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(message);
        sb2.append(" at path: ");
        sb2.append(this.path.getPath());
        sb2.append(strRelease);
        throw JsonExceptionsKt.JsonDecodingException(i, StringBuilderCache.release(sb2), getSource());
    }

    public static /* synthetic */ boolean tryConsumeNull$default(AbstractJsonLexer abstractJsonLexer, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            return abstractJsonLexer.tryConsumeNull(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
    }

    private final void writeRange(int i, int i2, boolean z, Function1<? super String, Unit> function1) {
        if (z) {
            function1.invoke(decodedString(i, i2));
        } else {
            function1.invoke(substring(i, i2));
        }
    }

    public static /* synthetic */ Void fail$kotlinx_serialization_json$default(AbstractJsonLexer abstractJsonLexer, byte b, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return abstractJsonLexer.fail$kotlinx_serialization_json(b, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public static /* synthetic */ Void fail$default(AbstractJsonLexer abstractJsonLexer, String str, int i, String str2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = abstractJsonLexer.currentPosition;
            }
            if ((i2 & 4) != 0) {
                str2 = "";
            }
            return abstractJsonLexer.fail(str, i, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public static /* synthetic */ void require$kotlinx_serialization_json$default(AbstractJsonLexer abstractJsonLexer, boolean z, int i, Function0 message, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = abstractJsonLexer.currentPosition;
            }
            Intrinsics.checkNotNullParameter(message, "message");
            if (z) {
                return;
            }
            fail$default(abstractJsonLexer, (String) message.invoke(), i, null, 4, null);
            throw new KotlinNothingValueException();
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: require");
    }
}
