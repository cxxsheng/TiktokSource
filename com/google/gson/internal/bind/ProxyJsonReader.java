package com.google.gson.internal.bind;

import X.C1290830jaQ;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.Reader;

/* loaded from: classes21.dex */
public class ProxyJsonReader extends JsonReader {
    public static final Reader UNREADABLE_READER = new Reader() { // from class: com.google.gson.internal.bind.ProxyJsonReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };
    public final C1290830jaQ objectTree;
    public final JsonReader proxy;

    public C1290830jaQ getObjectTree() {
        return this.objectTree;
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.proxy.close();
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        return this.proxy.getPath();
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() {
        return this.proxy.hasNext();
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() {
        return this.proxy.nextBoolean();
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() {
        return this.proxy.nextDouble();
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() {
        return this.proxy.nextInt();
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() {
        return this.proxy.nextLong();
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() {
        return this.proxy.nextName();
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() {
        this.proxy.nextNull();
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() {
        return this.proxy.nextString();
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() {
        return this.proxy.peek();
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() {
        this.proxy.skipValue();
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return this.proxy.toString();
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() {
        this.proxy.beginArray();
        this.objectTree.LIZ.add(C1290830jaQ.LIZJ);
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() {
        this.proxy.beginObject();
        this.objectTree.LIZ.add(C1290830jaQ.LIZJ);
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() {
        this.objectTree.LIZ.add(C1290830jaQ.LIZLLL);
        this.proxy.endArray();
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() {
        this.objectTree.LIZ.add(C1290830jaQ.LIZLLL);
        this.proxy.endObject();
    }

    public static void promoteNameToValue(ProxyJsonReader proxyJsonReader) {
        JsonReaderInternalAccess.INSTANCE.promoteNameToValue(proxyJsonReader.proxy);
    }

    public ProxyJsonReader(JsonReader jsonReader, C1290830jaQ c1290830jaQ) {
        super(UNREADABLE_READER);
        this.proxy = jsonReader;
        this.objectTree = c1290830jaQ;
    }

    public static void setLenient(ProxyJsonReader proxyJsonReader, boolean z) {
        proxyJsonReader.setLenient(z);
        proxyJsonReader.proxy.setLenient(z);
    }
}
