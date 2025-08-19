package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class Composer {
    public final InternalJsonWriter writer;
    public boolean writingFirst;

    public void indent() {
        this.writingFirst = true;
    }

    public void nextItem() {
        this.writingFirst = false;
    }

    public void nextItemIfNotFirst() {
        this.writingFirst = false;
    }

    public void space() {
    }

    public void unIndent() {
    }

    public final boolean getWritingFirst() {
        return this.writingFirst;
    }

    public final void setWritingFirst(boolean z) {
        this.writingFirst = z;
    }

    public void print(short s) {
        this.writer.writeLong(s);
    }

    public Composer(InternalJsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.writer = writer;
        this.writingFirst = true;
    }

    public void print(double d) {
        this.writer.write(String.valueOf(d));
    }

    public void printQuoted(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.writer.writeQuoted(value);
    }

    public void print(float f) {
        this.writer.write(String.valueOf(f));
    }

    public void print(boolean z) {
        this.writer.write(String.valueOf(z));
    }

    public void print(byte b) {
        this.writer.writeLong(b);
    }

    public void print(int i) {
        this.writer.writeLong(i);
    }

    public void print(long j) {
        this.writer.writeLong(j);
    }

    public final void print(char c) {
        this.writer.writeChar(c);
    }

    public final void print(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.writer.write(v);
    }
}
