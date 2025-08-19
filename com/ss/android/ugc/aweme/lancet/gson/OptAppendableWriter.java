package com.ss.android.ugc.aweme.lancet.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes21.dex */
public class OptAppendableWriter extends Writer {
    public final Appendable appendable;
    public final CurrentWrite currentWrite = new CurrentWrite();

    public static class CurrentWrite implements CharSequence {
        public String cachedString;
        public char[] chars;

        @Override // java.lang.CharSequence
        public int length() {
            return this.chars.length;
        }

        public CurrentWrite() {
        }

        @Override // java.lang.CharSequence
        public String toString() {
            if (this.cachedString == null) {
                this.cachedString = new String(this.chars);
            }
            return this.cachedString;
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return this.chars[i];
        }

        public void setChars(char[] cArr) {
            this.chars = cArr;
            this.cachedString = null;
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i, int i2) {
            return new String(this.chars, i, i2 - i);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) throws IOException {
        append(charSequence);
        return this;
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        this.appendable.append((char) i);
    }

    public OptAppendableWriter(Appendable appendable) {
        this.appendable = appendable;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        this.appendable.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        append(charSequence, i, i2);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        C$Gson$Preconditions.checkNotNull(str);
        this.appendable.append(str, i, i2 + i);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        this.appendable.append(charSequence, i, i2);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        this.currentWrite.setChars(cArr);
        this.appendable.append(this.currentWrite, i, i2 + i);
    }
}
