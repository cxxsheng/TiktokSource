package org.eclipse.mat.json;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class JSONTokener {
    public final String in;
    public int pos;

    public static int dehexchar(char c) {
        if (c < '0') {
            return -1;
        }
        if (c <= '9') {
            return c - '0';
        }
        char c2 = 'A';
        if (c < 'A') {
            return -1;
        }
        if (c > 'F') {
            c2 = 'a';
            if (c < 'a' || c > 'f') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    public void back() {
        int i = this.pos - 1;
        this.pos = i;
        if (i == -1) {
            this.pos = 0;
        }
    }

    public boolean more() {
        if (this.pos < this.in.length()) {
            return true;
        }
        return false;
    }

    public char nextClean() throws JSONException {
        int iNextCleanInternal = nextCleanInternal();
        if (iNextCleanInternal == -1) {
            return (char) 0;
        }
        return (char) iNextCleanInternal;
    }

    public char next() {
        if (this.pos < this.in.length()) {
            String str = this.in;
            int i = this.pos;
            this.pos = i + 1;
            return str.charAt(i);
        }
        return (char) 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" at character ");
        sb.append(this.pos);
        sb.append(" of ");
        sb.append(this.in);
        return StringBuilderCache.release(sb);
    }

    public Object nextValue() {
        int iNextCleanInternal = nextCleanInternal();
        if (iNextCleanInternal != -1) {
            if (iNextCleanInternal != 34 && iNextCleanInternal != 39) {
                if (iNextCleanInternal != 91) {
                    if (iNextCleanInternal != 123) {
                        this.pos--;
                        return readLiteral();
                    }
                    return readObject();
                }
                return readArray();
            }
            return nextString((char) iNextCleanInternal);
        }
        throw syntaxError("End of input");
    }

    private int nextCleanInternal() throws JSONException {
        while (this.pos < this.in.length()) {
            String str = this.in;
            int i = this.pos;
            this.pos = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                if (cCharAt != '/') {
                    return cCharAt;
                }
                if (this.pos == this.in.length()) {
                    return cCharAt;
                }
                char cCharAt2 = this.in.charAt(this.pos);
                if (cCharAt2 != '*' && cCharAt2 != '/') {
                    return cCharAt;
                }
                skipComment();
            }
        }
        return -1;
    }

    private JSONArray readArray() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        boolean z = false;
        while (true) {
            int iNextCleanInternal = nextCleanInternal();
            if (iNextCleanInternal != -1) {
                if (iNextCleanInternal != 44 && iNextCleanInternal != 59) {
                    if (iNextCleanInternal != 93) {
                        this.pos--;
                        jSONArray.put(nextValue());
                        int iNextCleanInternal2 = nextCleanInternal();
                        if (iNextCleanInternal2 != 44 && iNextCleanInternal2 != 59) {
                            if (iNextCleanInternal2 == 93) {
                                return jSONArray;
                            }
                            throw syntaxError("Unterminated array");
                        }
                    } else {
                        if (z) {
                            jSONArray.put((Object) null);
                        }
                        return jSONArray;
                    }
                } else {
                    jSONArray.put((Object) null);
                }
                z = true;
            } else {
                throw syntaxError("Unterminated array");
            }
        }
    }

    private char readEscapeCharacter() throws JSONException {
        String str = this.in;
        int i = this.pos;
        this.pos = i + 1;
        char cCharAt = str.charAt(i);
        if (cCharAt != 'b') {
            if (cCharAt != 'f') {
                if (cCharAt != 'n') {
                    if (cCharAt != 'r') {
                        if (cCharAt != 't') {
                            if (cCharAt != 'u') {
                                return cCharAt;
                            }
                            if (this.pos + 4 <= this.in.length()) {
                                String str2 = this.in;
                                int i2 = this.pos;
                                String strSubstring = str2.substring(i2, i2 + 4);
                                this.pos += 4;
                                return (char) Integer.parseInt(strSubstring, 16);
                            }
                            throw syntaxError("Unterminated escape sequence");
                        }
                        return '\t';
                    }
                    return '\r';
                }
                return '\n';
            }
            return '\f';
        }
        return '\b';
    }

    private void skipComment() throws JSONException {
        String str = this.in;
        int i = this.pos;
        this.pos = i + 1;
        if (str.charAt(i) == '*') {
            int iIndexOf = this.in.indexOf("*/", this.pos);
            if (iIndexOf != -1) {
                this.pos = iIndexOf + 2;
                return;
            }
            throw syntaxError("Unterminated comment");
        }
        while (this.pos < this.in.length()) {
            char cCharAt = this.in.charAt(this.pos);
            if (cCharAt != '\r' && cCharAt != '\n') {
                this.pos++;
            } else {
                this.pos++;
                return;
            }
        }
    }

    private Object readLiteral() throws JSONException, NumberFormatException {
        String strSubstring;
        int i;
        String strNextToInternal = nextToInternal("{}[]/\\:,=;# \t\f");
        if (strNextToInternal.length() != 0) {
            if ("null".equalsIgnoreCase(strNextToInternal)) {
                return JSONObject.NULL;
            }
            if ("true".equalsIgnoreCase(strNextToInternal)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(strNextToInternal)) {
                return Boolean.FALSE;
            }
            if (strNextToInternal.indexOf(46) == -1) {
                if (!strNextToInternal.startsWith("0x") && !strNextToInternal.startsWith("0X")) {
                    if (strNextToInternal.startsWith("0") && strNextToInternal.length() > 1) {
                        strSubstring = strNextToInternal.substring(1);
                        i = 8;
                    } else {
                        i = 10;
                        strSubstring = strNextToInternal;
                    }
                } else {
                    strSubstring = strNextToInternal.substring(2);
                    i = 16;
                }
                try {
                    long j = Long.parseLong(strSubstring, i);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        return Integer.valueOf((int) j);
                    }
                    return Long.valueOf(j);
                } catch (NumberFormatException unused) {
                }
            }
            try {
                return Double.valueOf(strNextToInternal);
            } catch (NumberFormatException unused2) {
                return new String(strNextToInternal);
            }
        }
        throw syntaxError("Expected literal value");
    }

    private JSONObject readObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int iNextCleanInternal = nextCleanInternal();
        if (iNextCleanInternal == 125) {
            return jSONObject;
        }
        if (iNextCleanInternal != -1) {
            this.pos--;
        }
        while (true) {
            Object objNextValue = nextValue();
            if (!(objNextValue instanceof String)) {
                if (objNextValue == null) {
                    throw syntaxError("Names cannot be null");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Names must be strings, but ");
                sb.append(objNextValue);
                sb.append(" is of type ");
                sb.append(objNextValue.getClass().getName());
                throw syntaxError(StringBuilderCache.release(sb));
            }
            int iNextCleanInternal2 = nextCleanInternal();
            if (iNextCleanInternal2 != 58 && iNextCleanInternal2 != 61) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Expected ':' after ");
                sb2.append(objNextValue);
                throw syntaxError(StringBuilderCache.release(sb2));
            }
            if (this.pos < this.in.length() && this.in.charAt(this.pos) == '>') {
                this.pos++;
            }
            jSONObject.put((String) objNextValue, nextValue());
            int iNextCleanInternal3 = nextCleanInternal();
            if (iNextCleanInternal3 != 44 && iNextCleanInternal3 != 59) {
                if (iNextCleanInternal3 == 125) {
                    return jSONObject;
                }
                throw syntaxError("Unterminated object");
            }
        }
    }

    public JSONTokener(String str) {
        this.in = str;
    }

    public String nextTo(char c) {
        return nextToInternal(String.valueOf(c)).trim();
    }

    public char skipTo(char c) {
        int iIndexOf = this.in.indexOf(c, this.pos);
        if (iIndexOf != -1) {
            this.pos = iIndexOf;
            return c;
        }
        return (char) 0;
    }

    public String nextTo(String str) {
        if (str != null) {
            return nextToInternal(str).trim();
        }
        throw null;
    }

    public void skipPast(String str) {
        int length;
        int iIndexOf = this.in.indexOf(str, this.pos);
        if (iIndexOf == -1) {
            length = this.in.length();
        } else {
            length = str.length() + iIndexOf;
        }
        this.pos = length;
    }

    public JSONException syntaxError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(this);
        return new JSONException(StringBuilderCache.release(sb));
    }

    private String nextToInternal(String str) {
        int i = this.pos;
        while (this.pos < this.in.length()) {
            char cCharAt = this.in.charAt(this.pos);
            if (cCharAt != '\r' && cCharAt != '\n' && str.indexOf(cCharAt) == -1) {
                this.pos++;
            } else {
                return this.in.substring(i, this.pos);
            }
        }
        return this.in.substring(i);
    }

    public String next(int i) throws JSONException {
        if (this.pos + i <= this.in.length()) {
            String str = this.in;
            int i2 = this.pos;
            String strSubstring = str.substring(i2, i2 + i);
            this.pos += i;
            return strSubstring;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" is out of bounds");
        throw syntaxError(StringBuilderCache.release(sb));
    }

    public char next(char c) throws JSONException {
        char next = next();
        if (next == c) {
            return next;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ");
        sb.append(c);
        sb.append(" but was ");
        sb.append(next);
        throw syntaxError(StringBuilderCache.release(sb));
    }

    public String nextString(char c) throws JSONException {
        int i = this.pos;
        StringBuilder sb = null;
        while (this.pos < this.in.length()) {
            String str = this.in;
            int i2 = this.pos;
            this.pos = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt == c) {
                if (sb == null) {
                    return new String(this.in.substring(i, this.pos - 1));
                }
                sb.append((CharSequence) this.in, i, this.pos - 1);
                return sb.toString();
            }
            if (cCharAt == '\\') {
                if (this.pos != this.in.length()) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append((CharSequence) this.in, i, this.pos - 1);
                    sb.append(readEscapeCharacter());
                    i = this.pos;
                } else {
                    throw syntaxError("Unterminated escape sequence");
                }
            }
        }
        throw syntaxError("Unterminated string");
    }
}
