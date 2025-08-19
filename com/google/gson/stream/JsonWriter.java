package com.google.gson.stream;

import X.C1258540ikL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes21.dex */
public class JsonWriter implements Closeable, Flushable {
    public static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    public static final String[] REPLACEMENT_CHARS = new String[128];
    public String deferredName;
    public boolean htmlSafe;
    public String indent;
    public boolean lenient;
    public final Writer out;
    public String separator;
    public boolean serializeNulls;
    public int[] stack = new int[32];
    public int stackSize;

    public JsonWriter value(Number number) {
        com_google_gson_stream_JsonWriter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_JsonWriter_value(this, number);
        return this;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    private void writeDeferredName() throws IOException {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public JsonWriter beginArray() {
        writeDeferredName();
        open(1, "[");
        return this;
    }

    public JsonWriter beginObject() {
        writeDeferredName();
        open(3, "{");
        return this;
    }

    public JsonWriter endArray() {
        close(1, 2, "]");
        return this;
    }

    public JsonWriter endObject() {
        close(3, 5, "}");
        return this;
    }

    private void newline() throws IOException {
        if (this.indent == null) {
            return;
        }
        this.out.write("\n");
        int i = this.stackSize;
        for (int i2 = 1; i2 < i; i2++) {
            this.out.write(this.indent);
        }
    }

    private int peek() {
        int i = this.stackSize;
        if (i != 0) {
            return this.stack[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i = this.stackSize;
        if (i <= 1 && (i != 1 || this.stack[0] == 7)) {
            this.stackSize = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public void flush() throws IOException {
        if (this.stackSize != 0) {
            this.out.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public JsonWriter nullValue() {
        if (this.deferredName != null) {
            if (this.serializeNulls) {
                writeDeferredName();
            } else {
                this.deferredName = null;
                return this;
            }
        }
        beforeValue();
        this.out.write("null");
        return this;
    }

    private void beforeName() throws IOException {
        int iPeek = peek();
        if (iPeek == 5) {
            this.out.write(44);
        } else if (iPeek != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        newline();
        replaceTop(4);
    }

    static {
        int i = 0;
        do {
            REPLACEMENT_CHARS[i] = String.format("\\u%04x", Integer.valueOf(i));
            i++;
        } while (i <= 31);
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    private void beforeValue() throws IOException {
        int iPeek = peek();
        if (iPeek != 1) {
            if (iPeek != 2) {
                if (iPeek != 4) {
                    if (iPeek != 6) {
                        if (iPeek == 7) {
                            if (!this.lenient) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    replaceTop(7);
                    return;
                }
                this.out.append((CharSequence) this.separator);
                replaceTop(5);
                return;
            }
            this.out.append(',');
            newline();
            return;
        }
        replaceTop(2);
        newline();
    }

    public final void setHtmlSafe(boolean z) {
        this.htmlSafe = z;
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    public final void setSerializeNulls(boolean z) {
        this.serializeNulls = z;
    }

    private void replaceTop(int i) {
        this.stack[this.stackSize - 1] = i;
    }

    public JsonWriter value(long j) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(Long.toString(j));
        return this;
    }

    private void push(int i) {
        int i2 = this.stackSize;
        int[] iArr = this.stack;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.stack = iArr2;
        }
        int[] iArr3 = this.stack;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        iArr3[i3] = i;
    }

    public JsonWriter jsonValue(String str) throws IOException {
        if (str == null) {
            nullValue();
            return this;
        }
        writeDeferredName();
        beforeValue();
        this.out.append((CharSequence) str);
        return this;
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.indent = null;
            this.separator = Constants.COLON_SEPARATOR;
        } else {
            this.indent = str;
            this.separator = ": ";
        }
    }

    public JsonWriter value(boolean z) {
        String str;
        writeDeferredName();
        beforeValue();
        Writer writer = this.out;
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    public JsonWriter(Writer writer) {
        push(6);
        this.separator = Constants.COLON_SEPARATOR;
        this.serializeNulls = true;
        if (writer != null) {
            this.out = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    public JsonWriter name(String str) {
        if (str != null) {
            if (this.deferredName == null) {
                if (this.stackSize != 0) {
                    this.deferredName = str;
                    return this;
                }
                throw new IllegalStateException("JsonWriter is closed.");
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("name == null");
    }

    public JsonWriter value(Boolean bool) {
        String str;
        if (bool == null) {
            nullValue();
            return this;
        }
        writeDeferredName();
        beforeValue();
        Writer writer = this.out;
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void string(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.htmlSafe
            if (r0 == 0) goto L42
            java.lang.String[] r7 = com.google.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS
        L6:
            java.io.Writer r0 = r8.out
            java.lang.String r6 = "\""
            r0.write(r6)
            int r5 = r9.length()
            r4 = 0
            r3 = 0
        L13:
            if (r4 >= r5) goto L45
            char r1 = r9.charAt(r4)
            r0 = 128(0x80, float:1.794E-43)
            if (r1 >= r0) goto L24
            r2 = r7[r1]
            if (r2 != 0) goto L2a
        L21:
            int r4 = r4 + 1
            goto L13
        L24:
            r0 = 8232(0x2028, float:1.1535E-41)
            if (r1 != r0) goto L3b
            java.lang.String r2 = "\\u2028"
        L2a:
            if (r3 >= r4) goto L33
            java.io.Writer r1 = r8.out
            int r0 = r4 - r3
            r1.write(r9, r3, r0)
        L33:
            java.io.Writer r0 = r8.out
            r0.write(r2)
            int r3 = r4 + 1
            goto L21
        L3b:
            r0 = 8233(0x2029, float:1.1537E-41)
            if (r1 != r0) goto L21
            java.lang.String r2 = "\\u2029"
            goto L2a
        L42:
            java.lang.String[] r7 = com.google.gson.stream.JsonWriter.REPLACEMENT_CHARS
            goto L6
        L45:
            if (r3 >= r5) goto L4d
            java.io.Writer r0 = r8.out
            int r5 = r5 - r3
            r0.write(r9, r3, r5)
        L4d:
            java.io.Writer r0 = r8.out
            r0.write(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.string(java.lang.String):void");
    }

    public JsonWriter com_google_gson_stream_JsonWriter__value$___twin___(Number number) throws IOException {
        if (number == null) {
            nullValue();
            return this;
        }
        writeDeferredName();
        String string = number.toString();
        if (this.lenient || (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN"))) {
            beforeValue();
            this.out.append((CharSequence) string);
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Numeric values must be finite, but was ");
        sb.append(number);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public JsonWriter value(String str) {
        if (str == null) {
            nullValue();
            return this;
        }
        writeDeferredName();
        beforeValue();
        string(str);
        return this;
    }

    public JsonWriter value(double d) throws IOException {
        writeDeferredName();
        if (this.lenient || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            beforeValue();
            this.out.append((CharSequence) Double.toString(d));
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Numeric values must be finite, but was ");
        sb.append(d);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    private JsonWriter open(int i, String str) throws IOException {
        beforeValue();
        push(i);
        this.out.write(str);
        return this;
    }

    public static JsonWriter com_google_gson_stream_JsonWriter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_JsonWriter_value(JsonWriter jsonWriter, Number number) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (!jsonWriter.isLenient() && number != null && GsonOptLancet.sWriteDeferredNameMethod != null && GsonOptLancet.sBeforeValueMethod != null && C1258540ikL.LIZ == 1 && GsonOptLancet.alwaysCreatesValidJsonNumber(number.getClass())) {
            try {
                GsonOptLancet.sWriteDeferredNameMethod.invoke(jsonWriter, new Object[0]);
                String string = number.toString();
                GsonOptLancet.sBeforeValueMethod.invoke(jsonWriter, new Object[0]);
                jsonWriter.out.append((CharSequence) string);
            } catch (Exception unused) {
            }
            return jsonWriter;
        }
        jsonWriter.com_google_gson_stream_JsonWriter__value$___twin___(number);
        return jsonWriter;
    }

    private JsonWriter close(int i, int i2, String str) throws IOException {
        int iPeek = peek();
        if (iPeek != i2 && iPeek != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName == null) {
            this.stackSize--;
            if (iPeek == i2) {
                newline();
            }
            this.out.write(str);
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dangling name: ");
        sb.append(this.deferredName);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
