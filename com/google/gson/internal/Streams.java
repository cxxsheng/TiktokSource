package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import com.ss.android.ugc.aweme.lancet.gson.OptAppendableWriter;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes21.dex */
public final class Streams {
    public static Writer writerForAppendable(Appendable appendable) {
        return com_google_gson_internal_Streams_com_ss_android_ugc_aweme_lancet_GsonOptLancet_writerForAppendable(appendable);
    }

    public Streams() {
        throw new UnsupportedOperationException();
    }

    public static final class AppendableWriter extends Writer {
        public final Appendable appendable;
        public final CurrentWrite currentWrite = new CurrentWrite();

        public static class CurrentWrite implements CharSequence {
            public char[] chars;

            @Override // java.lang.CharSequence
            public int length() {
                return this.chars.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.chars[i];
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

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.appendable.append((char) i);
        }

        public AppendableWriter(Appendable appendable) {
            this.appendable = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            CurrentWrite currentWrite = this.currentWrite;
            currentWrite.chars = cArr;
            this.appendable.append(currentWrite, i, i2 + i);
        }
    }

    public static Writer com_google_gson_internal_Streams__writerForAppendable$___twin___(Appendable appendable) {
        if (appendable instanceof Writer) {
            return (Writer) appendable;
        }
        return new AppendableWriter(appendable);
    }

    public static Writer com_google_gson_internal_Streams_com_ss_android_ugc_aweme_lancet_GsonOptLancet_writerForAppendable(Appendable appendable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return com_google_gson_internal_Streams__writerForAppendable$___twin___(appendable);
        }
        if (!GsonOptLancet.sIsOpenNormalOpt) {
            return com_google_gson_internal_Streams__writerForAppendable$___twin___(appendable);
        }
        if (appendable instanceof Writer) {
            return (Writer) appendable;
        }
        return new OptAppendableWriter(appendable);
    }

    public static JsonElement parse(JsonReader jsonReader) {
        try {
            try {
                jsonReader.peek();
                try {
                    return TypeAdapters.JSON_ELEMENT.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
                } catch (EOFException e) {
                    throw new JsonSyntaxException(e);
                }
            } catch (EOFException unused) {
                return JsonNull.INSTANCE;
            }
        } catch (MalformedJsonException e2) {
            throw new JsonSyntaxException(e2);
        } catch (IOException e3) {
            throw new JsonIOException(e3);
        } catch (NumberFormatException e4) {
            throw new JsonSyntaxException(e4);
        }
    }

    public static void write(JsonElement jsonElement, JsonWriter jsonWriter) {
        TypeAdapters.JSON_ELEMENT.write(jsonWriter, jsonElement);
    }
}
