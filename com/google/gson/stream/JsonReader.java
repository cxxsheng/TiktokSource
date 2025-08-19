package com.google.gson.stream;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import com.ss.android.ugc.aweme.experiment.GsonOptV2AB;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes21.dex */
public class JsonReader implements Closeable {
    public static final char[] NON_EXECUTE_PREFIX = ")]}'\n".toCharArray();
    public final char[] buffer = new char[1024];
    public final Reader in;
    public boolean lenient;
    public int limit;
    public int lineNumber;
    public int lineStart;
    public int[] pathIndices;
    public String[] pathNames;
    public int peeked;
    public long peekedLong;
    public int peekedNumberLength;
    public String peekedString;
    public int pos;
    public int[] stack;
    public int stackSize;

    public void skipValue() {
        com_google_gson_stream_JsonReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_JsonReaderSkipValue(this);
    }

    public final boolean isLenient() {
        return this.lenient;
    }

    static {
        JsonReaderInternalAccess.INSTANCE = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.JsonReader.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            public void promoteNameToValue(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    ((JsonTreeReader) jsonReader).promoteNameToValue();
                    return;
                }
                int iDoPeek = jsonReader.peeked;
                if (iDoPeek == 0) {
                    iDoPeek = jsonReader.doPeek();
                }
                if (iDoPeek == 13) {
                    jsonReader.peeked = 9;
                    return;
                }
                if (iDoPeek == 12) {
                    jsonReader.peeked = 8;
                    return;
                }
                if (iDoPeek == 14) {
                    jsonReader.peeked = 10;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected a name but was ");
                sb.append(jsonReader.peek());
                sb.append(jsonReader.locationString());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        };
    }

    private void checkLenient() throws IOException {
        if (this.lenient) {
        } else {
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    public boolean hasNext() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2 && iDoPeek != 4) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(locationString());
        return StringBuilderCache.release(sb);
    }

    private void consumeNonExecutePrefix() throws IOException {
        nextNonWhitespace(true);
        int i = this.pos - 1;
        this.pos = i;
        char[] cArr = NON_EXECUTE_PREFIX;
        if (i + cArr.length > this.limit && !fillBuffer(cArr.length)) {
            return;
        }
        int i2 = 0;
        while (true) {
            char[] cArr2 = NON_EXECUTE_PREFIX;
            if (i2 < cArr2.length) {
                if (this.buffer[this.pos + i2] != cArr2[i2]) {
                    return;
                } else {
                    i2++;
                }
            } else {
                this.pos += cArr2.length;
                return;
            }
        }
    }

    private void skipToEndOfLine() {
        char c;
        do {
            if (this.pos < this.limit || fillBuffer(1)) {
                char[] cArr = this.buffer;
                int i = this.pos;
                int i2 = i + 1;
                this.pos = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.lineNumber++;
                    this.lineStart = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    public void beginArray() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            push(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected BEGIN_ARRAY but was ");
            sb.append(peek());
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public void beginObject() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            push(3);
            this.peeked = 0;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected BEGIN_OBJECT but was ");
            sb.append(peek());
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public void endArray() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 4) {
            int i = this.stackSize - 1;
            this.stackSize = i;
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
            this.peeked = 0;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected END_ARRAY but was ");
        sb.append(peek());
        sb.append(locationString());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public String locationString() {
        int i = this.lineNumber + 1;
        int i2 = (this.pos - this.lineStart) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" at line ");
        sb.append(i);
        sb.append(" column ");
        sb.append(i2);
        sb.append(" path ");
        sb.append(getPath());
        return StringBuilderCache.release(sb);
    }

    public void nextNull() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 7) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected null but was ");
        sb.append(peek());
        sb.append(locationString());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0053, code lost:
    
        checkLenient();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void skipUnquotedValue() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r3 = 0
        L1:
            int r2 = r4.pos
            int r1 = r2 + r3
            int r0 = r4.limit
            if (r1 >= r0) goto L48
            char[] r0 = r4.buffer
            int r2 = r2 + r3
            char r1 = r0[r2]
            r0 = 9
            if (r1 == r0) goto L56
            r0 = 10
            if (r1 == r0) goto L56
            r0 = 12
            if (r1 == r0) goto L56
            r0 = 13
            if (r1 == r0) goto L56
            r0 = 32
            if (r1 == r0) goto L56
            r0 = 35
            if (r1 == r0) goto L53
            r0 = 44
            if (r1 == r0) goto L56
            r0 = 47
            if (r1 == r0) goto L53
            r0 = 61
            if (r1 == r0) goto L53
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 == r0) goto L56
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 == r0) goto L56
            r0 = 58
            if (r1 == r0) goto L56
            r0 = 59
            if (r1 == r0) goto L53
            switch(r1) {
                case 91: goto L56;
                case 92: goto L53;
                case 93: goto L56;
                default: goto L45;
            }
        L45:
            int r3 = r3 + 1
            goto L1
        L48:
            int r2 = r2 + r3
            r4.pos = r2
            r0 = 1
            boolean r0 = r4.fillBuffer(r0)
            if (r0 != 0) goto L0
            return
        L53:
            r4.checkLenient()
        L56:
            int r0 = r4.pos
            int r0 = r0 + r3
            r4.pos = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.skipUnquotedValue():void");
    }

    public void com_google_gson_stream_JsonReader__skipValue$___twin___() throws IOException {
        int i = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                push(1);
            } else if (iDoPeek == 1) {
                push(3);
            } else if (iDoPeek == 4 || iDoPeek == 2) {
                this.stackSize--;
                i--;
                this.peeked = 0;
            } else {
                if (iDoPeek != 14 && iDoPeek != 10) {
                    if (iDoPeek != 8 && iDoPeek != 12) {
                        if (iDoPeek != 9 && iDoPeek != 13) {
                            if (iDoPeek == 16) {
                                this.pos += this.peekedNumberLength;
                            }
                        } else {
                            skipQuotedValue('\"');
                        }
                    } else {
                        skipQuotedValue('\'');
                    }
                } else {
                    skipUnquotedValue();
                }
                this.peeked = 0;
            }
            i++;
            this.peeked = 0;
        } while (i != 0);
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.pathNames[i2 - 1] = "null";
    }

    public void endObject() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 2) {
            int i = this.stackSize - 1;
            this.stackSize = i;
            this.pathNames[i] = null;
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
            this.peeked = 0;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected END_OBJECT but was ");
        sb.append(peek());
        sb.append(locationString());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.stackSize;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.stack[i2];
            if (i3 != 1 && i3 != 2) {
                if (i3 == 3 || i3 == 4 || i3 == 5) {
                    sb.append('.');
                    String str = this.pathNames[i2];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            } else {
                sb.append('[');
                sb.append(this.pathIndices[i2]);
                sb.append(']');
            }
        }
        return sb.toString();
    }

    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iDoPeek == 6) {
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected a boolean but was ");
        sb.append(peek());
        sb.append(locationString());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public String nextName() {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue('\'');
        } else if (iDoPeek == 13) {
            strNextQuotedValue = nextQuotedValue('\"');
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected a name but was ");
            sb.append(peek());
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    public JsonToken peek() {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0058, code lost:
    
        checkLenient();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String nextUnquotedValue() throws java.io.IOException {
        /*
            r6 = this;
            r2 = 0
            r3 = 0
        L2:
            r4 = 0
        L3:
            int r5 = r6.pos
            int r1 = r5 + r4
            int r0 = r6.limit
            if (r1 >= r0) goto L4a
            char[] r0 = r6.buffer
            int r5 = r5 + r4
            char r1 = r0[r5]
            r0 = 9
            if (r1 == r0) goto L5b
            r0 = 10
            if (r1 == r0) goto L5b
            r0 = 12
            if (r1 == r0) goto L5b
            r0 = 13
            if (r1 == r0) goto L5b
            r0 = 32
            if (r1 == r0) goto L5b
            r0 = 35
            if (r1 == r0) goto L58
            r0 = 44
            if (r1 == r0) goto L5b
            r0 = 47
            if (r1 == r0) goto L58
            r0 = 61
            if (r1 == r0) goto L58
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 == r0) goto L5b
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 == r0) goto L5b
            r0 = 58
            if (r1 == r0) goto L5b
            r0 = 59
            if (r1 == r0) goto L58
            switch(r1) {
                case 91: goto L5b;
                case 92: goto L58;
                case 93: goto L5b;
                default: goto L47;
            }
        L47:
            int r4 = r4 + 1
            goto L3
        L4a:
            char[] r0 = r6.buffer
            int r0 = r0.length
            if (r4 >= r0) goto L68
            int r0 = r4 + 1
            boolean r0 = r6.fillBuffer(r0)
            if (r0 == 0) goto L5b
            goto L3
        L58:
            r6.checkLenient()
        L5b:
            r3 = r4
            if (r2 != 0) goto L88
            java.lang.String r2 = new java.lang.String
            char[] r1 = r6.buffer
            int r0 = r6.pos
            r2.<init>(r1, r0, r3)
            goto L93
        L68:
            if (r2 != 0) goto L75
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r0 = 16
            int r0 = java.lang.Math.max(r4, r0)
            r2.<init>(r0)
        L75:
            char[] r1 = r6.buffer
            int r0 = r6.pos
            r2.append(r1, r0, r4)
            int r0 = r6.pos
            int r0 = r0 + r4
            r6.pos = r0
            r0 = 1
            boolean r0 = r6.fillBuffer(r0)
            if (r0 != 0) goto L2
        L88:
            char[] r1 = r6.buffer
            int r0 = r6.pos
            r2.append(r1, r0, r3)
            java.lang.String r2 = r2.toString()
        L93:
            int r0 = r6.pos
            int r0 = r0 + r3
            r6.pos = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.nextUnquotedValue():java.lang.String");
    }

    private int peekKeyword() {
        String str;
        String str2;
        int i;
        char c = this.buffer[this.pos];
        if (c != 't' && c != 'T') {
            if (c != 'f' && c != 'F') {
                if (c != 'n' && c != 'N') {
                    return 0;
                }
                str = "null";
                str2 = "NULL";
                i = 7;
            } else {
                str = "false";
                str2 = "FALSE";
                i = 6;
            }
        } else {
            str = "true";
            str2 = "TRUE";
            i = 5;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.pos + i2 >= this.limit && !fillBuffer(i2 + 1)) {
                return 0;
            }
            char c2 = this.buffer[this.pos + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || fillBuffer(length + 1)) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ac, code lost:
    
        if (isLiteral(r1) == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ae, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b0, code lost:
    
        if (r4 != 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00b2, code lost:
    
        if (r15 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b8, code lost:
    
        if (r2 != Long.MIN_VALUE) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ba, code lost:
    
        if (r16 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c0, code lost:
    
        if (r2 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c2, code lost:
    
        if (r16 != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c4, code lost:
    
        r2 = -r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00c5, code lost:
    
        r17.peekedLong = r2;
        r17.pos += r5;
        r17.peeked = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00d0, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00d1, code lost:
    
        if (r16 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00d4, code lost:
    
        if (r4 == 2) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d7, code lost:
    
        if (r4 == 4) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00da, code lost:
    
        if (r4 == 7) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00dc, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00de, code lost:
    
        r17.peekedNumberLength = r5;
        r17.peeked = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00e4, code lost:
    
        return 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int peekNumber() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.peekNumber():int");
    }

    private char readEscapeCharacter() throws IOException {
        int i;
        int i2;
        if (this.pos == this.limit && !fillBuffer(1)) {
            throw syntaxError("Unterminated escape sequence");
        }
        char[] cArr = this.buffer;
        int i3 = this.pos;
        int i4 = i3 + 1;
        this.pos = i4;
        char c = cArr[i3];
        if (c != '\n') {
            if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
                if (c != 'b') {
                    if (c != 'f') {
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c != 'r') {
                            if (c != 't') {
                                if (c == 'u') {
                                    if (i4 + 4 > this.limit && !fillBuffer(4)) {
                                        throw syntaxError("Unterminated escape sequence");
                                    }
                                    int i5 = this.pos;
                                    int i6 = i5 + 4;
                                    char c2 = 0;
                                    while (i5 < i6) {
                                        char c3 = this.buffer[i5];
                                        char c4 = (char) (c2 << 4);
                                        if (c3 >= '0') {
                                            if (c3 <= '9') {
                                                i2 = c3 - '0';
                                            } else if (c3 >= 'a') {
                                                if (c3 <= 'f') {
                                                    i = c3 - 'a';
                                                    i2 = i + 10;
                                                }
                                            } else if (c3 >= 'A' && c3 <= 'F') {
                                                i = c3 - 'A';
                                                i2 = i + 10;
                                            }
                                            c2 = (char) (c4 + i2);
                                            i5++;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("\\u");
                                        sb.append(new String(this.buffer, this.pos, 4));
                                        throw new NumberFormatException(StringBuilderCache.release(sb));
                                    }
                                    this.pos += 4;
                                    return c2;
                                }
                                throw syntaxError("Invalid escape sequence");
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
        } else {
            this.lineNumber++;
            this.lineStart = i4;
        }
        return c;
    }

    public double nextDouble() throws IOException, NumberFormatException {
        char c;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8) {
                if (iDoPeek == 9) {
                    c = '\"';
                } else if (iDoPeek == 10) {
                    this.peekedString = nextUnquotedValue();
                } else if (iDoPeek != 11) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expected a double but was ");
                    sb.append(peek());
                    sb.append(locationString());
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            } else {
                c = '\'';
            }
            this.peekedString = nextQuotedValue(c);
        }
        this.peeked = 11;
        double d = Double.parseDouble(this.peekedString);
        if (this.lenient || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr2 = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("JSON forbids NaN and infinities: ");
        sb2.append(d);
        sb2.append(locationString());
        throw new MalformedJsonException(StringBuilderCache.release(sb2));
    }

    public int nextInt() {
        char c;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            long j = this.peekedLong;
            int i = (int) j;
            if (j == i) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i2 = this.stackSize - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected an int but was ");
            sb.append(this.peekedLong);
            sb.append(locationString());
            throw new NumberFormatException(StringBuilderCache.release(sb));
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            try {
                if (iDoPeek != 8) {
                    if (iDoPeek != 9) {
                        if (iDoPeek == 10) {
                            this.peekedString = nextUnquotedValue();
                            int i3 = Integer.parseInt(this.peekedString);
                            this.peeked = 0;
                            int[] iArr2 = this.pathIndices;
                            int i4 = this.stackSize - 1;
                            iArr2[i4] = iArr2[i4] + 1;
                            return i3;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Expected an int but was ");
                        sb2.append(peek());
                        sb2.append(locationString());
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                    c = '\"';
                } else {
                    c = '\'';
                }
                int i32 = Integer.parseInt(this.peekedString);
                this.peeked = 0;
                int[] iArr22 = this.pathIndices;
                int i42 = this.stackSize - 1;
                iArr22[i42] = iArr22[i42] + 1;
                return i32;
            } catch (NumberFormatException unused) {
            }
            this.peekedString = nextQuotedValue(c);
        }
        this.peeked = 11;
        double d = Double.parseDouble(this.peekedString);
        int i5 = (int) d;
        if (i5 == d) {
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i6 = this.stackSize - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString());
    }

    public long nextLong() throws IOException, NumberFormatException {
        char c;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i = this.stackSize - 1;
            iArr[i] = iArr[i] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            try {
                if (iDoPeek != 8) {
                    if (iDoPeek != 9) {
                        if (iDoPeek == 10) {
                            this.peekedString = nextUnquotedValue();
                            long j = Long.parseLong(this.peekedString);
                            this.peeked = 0;
                            int[] iArr2 = this.pathIndices;
                            int i2 = this.stackSize - 1;
                            iArr2[i2] = iArr2[i2] + 1;
                            return j;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Expected a long but was ");
                        sb.append(peek());
                        sb.append(locationString());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    c = '\"';
                } else {
                    c = '\'';
                }
                long j2 = Long.parseLong(this.peekedString);
                this.peeked = 0;
                int[] iArr22 = this.pathIndices;
                int i22 = this.stackSize - 1;
                iArr22[i22] = iArr22[i22] + 1;
                return j2;
            } catch (NumberFormatException unused) {
            }
            this.peekedString = nextQuotedValue(c);
        }
        this.peeked = 11;
        double d = Double.parseDouble(this.peekedString);
        long j3 = (long) d;
        if (j3 == d) {
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i3 = this.stackSize - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return j3;
        }
        throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString());
    }

    public String nextString() {
        String str;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            str = nextUnquotedValue();
        } else if (iDoPeek == 8) {
            str = nextQuotedValue('\'');
        } else if (iDoPeek == 9) {
            str = nextQuotedValue('\"');
        } else if (iDoPeek == 11) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 15) {
            str = Long.toString(this.peekedLong);
        } else if (iDoPeek == 16) {
            str = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected a string but was ");
            sb.append(peek());
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i = this.stackSize - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public int doPeek() throws IOException {
        int iNextNonWhitespace;
        int[] iArr = this.stack;
        int i = this.stackSize;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iNextNonWhitespace2 = nextNonWhitespace(true);
            if (iNextNonWhitespace2 != 44) {
                if (iNextNonWhitespace2 != 59) {
                    if (iNextNonWhitespace2 == 93) {
                        this.peeked = 4;
                        return 4;
                    }
                    throw syntaxError("Unterminated array");
                }
                checkLenient();
            }
        } else if (i2 != 3 && i2 != 5) {
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iNextNonWhitespace3 = nextNonWhitespace(true);
                if (iNextNonWhitespace3 != 58) {
                    if (iNextNonWhitespace3 == 61) {
                        checkLenient();
                        if (this.pos < this.limit || fillBuffer(1)) {
                            char[] cArr = this.buffer;
                            int i3 = this.pos;
                            if (cArr[i3] == '>') {
                                this.pos = i3 + 1;
                            }
                        }
                    } else {
                        throw syntaxError("Expected ':'");
                    }
                }
            } else if (i2 == 6) {
                if (this.lenient) {
                    consumeNonExecutePrefix();
                }
                this.stack[this.stackSize - 1] = 7;
            } else if (i2 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 17;
                    return 17;
                }
                checkLenient();
                this.pos--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        } else {
            iArr[i - 1] = 4;
            if (i2 == 5 && (iNextNonWhitespace = nextNonWhitespace(true)) != 44) {
                if (iNextNonWhitespace != 59) {
                    if (iNextNonWhitespace == 125) {
                        this.peeked = 2;
                        return 2;
                    }
                    throw syntaxError("Unterminated object");
                }
                checkLenient();
            }
            int iNextNonWhitespace4 = nextNonWhitespace(true);
            if (iNextNonWhitespace4 != 34) {
                if (iNextNonWhitespace4 != 39) {
                    if (iNextNonWhitespace4 != 125) {
                        checkLenient();
                        this.pos--;
                        if (isLiteral((char) iNextNonWhitespace4)) {
                            this.peeked = 14;
                            return 14;
                        }
                        throw syntaxError("Expected name");
                    }
                    if (i2 != 5) {
                        this.peeked = 2;
                        return 2;
                    }
                    throw syntaxError("Expected name");
                }
                checkLenient();
                this.peeked = 12;
                return 12;
            }
            this.peeked = 13;
            return 13;
        }
        int iNextNonWhitespace5 = nextNonWhitespace(true);
        if (iNextNonWhitespace5 != 34) {
            if (iNextNonWhitespace5 != 39) {
                if (iNextNonWhitespace5 != 44 && iNextNonWhitespace5 != 59) {
                    if (iNextNonWhitespace5 != 91) {
                        if (iNextNonWhitespace5 != 93) {
                            if (iNextNonWhitespace5 != 123) {
                                this.pos--;
                                int iPeekKeyword = peekKeyword();
                                if (iPeekKeyword != 0) {
                                    return iPeekKeyword;
                                }
                                int iPeekNumber = peekNumber();
                                if (iPeekNumber != 0) {
                                    return iPeekNumber;
                                }
                                if (isLiteral(this.buffer[this.pos])) {
                                    checkLenient();
                                    this.peeked = 10;
                                    return 10;
                                }
                                throw syntaxError("Expected value");
                            }
                            this.peeked = 1;
                            return 1;
                        }
                        if (i2 == 1) {
                            this.peeked = 4;
                            return 4;
                        }
                    } else {
                        this.peeked = 3;
                        return 3;
                    }
                }
                if (i2 != 1 && i2 != 2) {
                    throw syntaxError("Unexpected value");
                }
                checkLenient();
                this.pos--;
                this.peeked = 7;
                return 7;
            }
            checkLenient();
            this.peeked = 8;
            return 8;
        }
        this.peeked = 9;
        return 9;
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    private IOException syntaxError(String str) throws MalformedJsonException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(locationString());
        throw new MalformedJsonException(StringBuilderCache.release(sb));
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.stack = iArr;
        int i = this.stackSize;
        this.stackSize = i + 1;
        iArr[i] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        if (reader != null) {
            this.in = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    private void push(int i) {
        int i2 = this.stackSize;
        int[] iArr = this.stack;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.pathIndices, 0, iArr3, 0, this.stackSize);
            System.arraycopy(this.pathNames, 0, strArr, 0, this.stackSize);
            this.stack = iArr2;
            this.pathIndices = iArr3;
            this.pathNames = strArr;
        }
        int[] iArr4 = this.stack;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        iArr4[i3] = i;
    }

    private void skipQuotedValue(char c) throws IOException {
        char[] cArr = this.buffer;
        do {
            int i = this.pos;
            int i2 = this.limit;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.pos = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.pos = i3;
                    readEscapeCharacter();
                    i = this.pos;
                    i2 = this.limit;
                } else {
                    if (c2 == '\n') {
                        this.lineNumber++;
                        this.lineStart = i3;
                    }
                    i = i3;
                }
            }
            this.pos = i;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private boolean fillBuffer(int i) throws IOException {
        int i2;
        char[] cArr = this.buffer;
        int i3 = this.lineStart;
        int i4 = this.pos;
        this.lineStart = i3 - i4;
        int i5 = this.limit;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.limit = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            Reader reader = this.in;
            int i7 = this.limit;
            int i8 = reader.read(cArr, i7, cArr.length - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.limit + i8;
            this.limit = i2;
            if (this.lineNumber == 0 && this.lineStart == 0 && i2 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.lineStart = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private boolean isLiteral(char c) throws IOException {
        if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
            if (c != '#') {
                if (c != ',') {
                    if (c != '/' && c != '=') {
                        if (c != '{' && c != '}' && c != ':') {
                            if (c != ';') {
                                switch (c) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            checkLenient();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r4 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        r1.append(r2, r3, r4 - r3);
        r9.pos = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String nextQuotedValue(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r2 = r9.buffer
            r1 = 0
        L3:
            int r4 = r9.pos
            int r8 = r9.limit
        L7:
            r3 = r4
        L8:
            r7 = 16
            r6 = 1
            if (r4 >= r8) goto L53
            int r5 = r4 + 1
            char r4 = r2[r4]
            if (r4 != r10) goto L1f
            r9.pos = r5
            int r5 = r5 - r3
            int r5 = r5 - r6
            if (r1 != 0) goto L76
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2, r3, r5)
            return r0
        L1f:
            r0 = 92
            if (r4 != r0) goto L45
            r9.pos = r5
            int r5 = r5 - r3
            int r5 = r5 - r6
            if (r1 != 0) goto L36
            int r0 = r5 + 1
            int r0 = r0 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = java.lang.Math.max(r0, r7)
            r1.<init>(r0)
        L36:
            r1.append(r2, r3, r5)
            char r0 = r9.readEscapeCharacter()
            r1.append(r0)
            int r4 = r9.pos
            int r8 = r9.limit
            goto L7
        L45:
            r0 = 10
            if (r4 != r0) goto L51
            int r0 = r9.lineNumber
            int r0 = r0 + 1
            r9.lineNumber = r0
            r9.lineStart = r5
        L51:
            r4 = r5
            goto L8
        L53:
            if (r1 != 0) goto L62
            int r0 = r4 - r3
            int r0 = r0 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = java.lang.Math.max(r0, r7)
            r1.<init>(r0)
        L62:
            int r0 = r4 - r3
            r1.append(r2, r3, r0)
            r9.pos = r4
            boolean r0 = r9.fillBuffer(r6)
            if (r0 != 0) goto L3
            java.lang.String r0 = "Unterminated string"
            java.io.IOException r0 = r9.syntaxError(r0)
            throw r0
        L76:
            r1.append(r2, r3, r5)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.nextQuotedValue(char):java.lang.String");
    }

    private boolean skipTo(String str) {
        int length = str.length();
        while (true) {
            if (this.pos + length > this.limit && !fillBuffer(length)) {
                return false;
            }
            char[] cArr = this.buffer;
            int i = this.pos;
            if (cArr[i] == '\n') {
                this.lineNumber++;
                this.lineStart = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.buffer[this.pos + i2] == str.charAt(i2)) {
                    }
                }
                return true;
            }
            this.pos++;
        }
    }

    private int nextNonWhitespace(boolean z) throws IOException {
        char[] cArr = this.buffer;
        int i = this.pos;
        int i2 = this.limit;
        while (true) {
            if (i == i2) {
                this.pos = i;
                if (!fillBuffer(1)) {
                    if (!z) {
                        return -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("End of input");
                    sb.append(locationString());
                    throw new EOFException(StringBuilderCache.release(sb));
                }
                i = this.pos;
                i2 = this.limit;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.lineNumber++;
                this.lineStart = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.pos = i3;
                    if (i3 == i2) {
                        this.pos = i3 - 1;
                        boolean zFillBuffer = fillBuffer(2);
                        this.pos++;
                        if (!zFillBuffer) {
                            return c;
                        }
                    }
                    checkLenient();
                    int i4 = this.pos;
                    char c2 = cArr[i4];
                    if (c2 != '*') {
                        if (c2 != '/') {
                            return c;
                        }
                        this.pos = i4 + 1;
                        skipToEndOfLine();
                        i = this.pos;
                        i2 = this.limit;
                    } else {
                        this.pos = i4 + 1;
                        if (skipTo("*/")) {
                            i = this.pos + 2;
                            i2 = this.limit;
                        } else {
                            throw syntaxError("Unterminated comment");
                        }
                    }
                } else if (c == '#') {
                    this.pos = i3;
                    checkLenient();
                    skipToEndOfLine();
                    i = this.pos;
                    i2 = this.limit;
                } else {
                    this.pos = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void com_google_gson_stream_JsonReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_JsonReaderSkipValue(JsonReader jsonReader) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (GsonOptLancet.sPushMethod != null && GsonOptLancet.sSkipQuotedValueMethod != null && GsonOptLancet.sSkipUnquotedValueMethod != null && GsonOptV2AB.LIZ()) {
            int iIntValue = Integer.valueOf(jsonReader.stackSize).intValue();
            int i = 0;
            do {
                try {
                    int iIntValue2 = Integer.valueOf(jsonReader.peeked).intValue();
                    if (iIntValue2 == 0) {
                        jsonReader.peek();
                        iIntValue2 = Integer.valueOf(jsonReader.peeked).intValue();
                    }
                    switch (iIntValue2) {
                        case 1:
                            GsonOptLancet.sPushMethod.invoke(jsonReader, 3);
                            iIntValue = Integer.valueOf(jsonReader.stackSize).intValue();
                            i++;
                            Integer num = 0;
                            jsonReader.peeked = num.intValue();
                            break;
                        case 2:
                            if (i == 0) {
                                jsonReader.pathNames[iIntValue - 1] = null;
                            }
                            iIntValue--;
                            jsonReader.stackSize = Integer.valueOf(iIntValue).intValue();
                            break;
                        case 3:
                            GsonOptLancet.sPushMethod.invoke(jsonReader, 1);
                            iIntValue = Integer.valueOf(jsonReader.stackSize).intValue();
                            i++;
                            Integer num2 = 0;
                            jsonReader.peeked = num2.intValue();
                            break;
                        case 4:
                            iIntValue--;
                            jsonReader.stackSize = Integer.valueOf(iIntValue).intValue();
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 11:
                        case 15:
                        default:
                            Integer num22 = 0;
                            jsonReader.peeked = num22.intValue();
                            break;
                        case 8:
                            GsonOptLancet.sSkipQuotedValueMethod.invoke(jsonReader, '\'');
                            Integer num222 = 0;
                            jsonReader.peeked = num222.intValue();
                            break;
                        case 9:
                            GsonOptLancet.sSkipQuotedValueMethod.invoke(jsonReader, '\"');
                            Integer num2222 = 0;
                            jsonReader.peeked = num2222.intValue();
                            break;
                        case 10:
                            GsonOptLancet.sSkipUnquotedValueMethod.invoke(jsonReader, new Object[0]);
                            Integer num22222 = 0;
                            jsonReader.peeked = num22222.intValue();
                            break;
                        case 12:
                            GsonOptLancet.sSkipQuotedValueMethod.invoke(jsonReader, '\'');
                            if (i == 0) {
                                jsonReader.pathNames[iIntValue - 1] = "<skipped>";
                            }
                            Integer num222222 = 0;
                            jsonReader.peeked = num222222.intValue();
                            break;
                        case 13:
                            GsonOptLancet.sSkipQuotedValueMethod.invoke(jsonReader, '\"');
                            if (i == 0) {
                                jsonReader.pathNames[iIntValue - 1] = "<skipped>";
                            }
                            Integer num2222222 = 0;
                            jsonReader.peeked = num2222222.intValue();
                            break;
                        case 14:
                            GsonOptLancet.sSkipUnquotedValueMethod.invoke(jsonReader, new Object[0]);
                            if (i == 0) {
                                jsonReader.pathNames[iIntValue - 1] = "<skipped>";
                            }
                            Integer num22222222 = 0;
                            jsonReader.peeked = num22222222.intValue();
                            break;
                        case 16:
                            jsonReader.pos = Integer.valueOf(Integer.valueOf(jsonReader.pos).intValue() + Integer.valueOf(jsonReader.peekedNumberLength).intValue()).intValue();
                            Integer num222222222 = 0;
                            jsonReader.peeked = num222222222.intValue();
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            return;
                    }
                    i--;
                    Integer num2222222222 = 0;
                    jsonReader.peeked = num2222222222.intValue();
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                    jsonReader.com_google_gson_stream_JsonReader__skipValue$___twin___();
                    return;
                }
            } while (i > 0);
            int[] iArr = jsonReader.pathIndices;
            int i2 = iIntValue - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        jsonReader.com_google_gson_stream_JsonReader__skipValue$___twin___();
    }
}
