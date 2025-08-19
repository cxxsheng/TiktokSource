package com.google.gson.internal.bind;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.ss.android.ugc.aweme.experiment.GsonOptV2AB;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes21.dex */
public final class JsonTreeReader extends JsonReader {
    public int[] pathIndices;
    public String[] pathNames;
    public Object[] stack;
    public int stackSize;
    public static final Reader UNREADABLE_READER = new Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };
    public static final Object SENTINEL_CLOSED = new Object();

    @Override // com.google.gson.stream.JsonReader
    public void endObject() {
        com_google_gson_internal_bind_JsonTreeReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_endObject(this);
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() {
        com_google_gson_internal_bind_JsonTreeReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_jsonTreeReaderSkipValue(this);
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return "JsonTreeReader";
    }

    private Object peekStack() {
        return this.stack[this.stackSize - 1];
    }

    private Object popStack() {
        Object[] objArr = this.stack;
        int i = this.stackSize - 1;
        this.stackSize = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.stack = new Object[]{SENTINEL_CLOSED};
        this.stackSize = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() {
        JsonToken jsonTokenPeek = peek();
        if (jsonTokenPeek != JsonToken.END_OBJECT && jsonTokenPeek != JsonToken.END_ARRAY) {
            return true;
        }
        return false;
    }

    private String locationString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" at path ");
        sb.append(getPath());
        return StringBuilderCache.release(sb);
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() {
        expect(JsonToken.BEGIN_ARRAY);
        push(((JsonArray) peekStack()).iterator());
        this.pathIndices[this.stackSize - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() {
        expect(JsonToken.BEGIN_OBJECT);
        push(((JsonObject) peekStack()).entrySet().iterator());
    }

    public void com_google_gson_internal_bind_JsonTreeReader__endObject$___twin___() {
        expect(JsonToken.END_OBJECT);
        popStack();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() {
        expect(JsonToken.END_ARRAY);
        popStack();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() {
        expect(JsonToken.BOOLEAN);
        boolean asBoolean = ((JsonElement) popStack()).getAsBoolean();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asBoolean;
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() {
        expect(JsonToken.NULL);
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public void com_google_gson_internal_bind_JsonTreeReader__skipValue$___twin___() {
        if (peek() == JsonToken.NAME) {
            nextName();
            this.pathNames[this.stackSize - 2] = "null";
        } else {
            popStack();
            int i = this.stackSize;
            if (i > 0) {
                this.pathNames[i - 1] = "null";
            }
        }
        int i2 = this.stackSize;
        if (i2 > 0) {
            int[] iArr = this.pathIndices;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() {
        expect(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) peekStack()).next();
        String str = (String) entry.getKey();
        this.pathNames[this.stackSize - 1] = str;
        push(entry.getValue());
        return str;
    }

    public void promoteNameToValue() {
        expect(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) peekStack()).next();
        push(entry.getValue());
        push(new JsonPrimitive((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (i < this.stackSize) {
            Object[] objArr = this.stack;
            Object obj = objArr[i];
            if (obj instanceof JsonArray) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.pathIndices[i]);
                    sb.append(']');
                }
            } else if (obj instanceof JsonObject) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String str = this.pathNames[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenPeek);
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        double asDouble = ((JsonElement) peekStack()).getAsDouble();
        if (isLenient() || (!Double.isNaN(asDouble) && !Double.isInfinite(asDouble))) {
            popStack();
            int i = this.stackSize;
            if (i > 0) {
                int[] iArr = this.pathIndices;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return asDouble;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("JSON forbids NaN and infinities: ");
        sb2.append(asDouble);
        throw new NumberFormatException(StringBuilderCache.release(sb2));
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenPeek);
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        int asInt = ((JsonElement) peekStack()).getAsInt();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asInt;
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenPeek);
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        long asLong = ((JsonElement) peekStack()).getAsLong();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asLong;
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.NUMBER) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(jsonToken);
            sb.append(" but was ");
            sb.append(jsonTokenPeek);
            sb.append(locationString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        String asString = ((JsonElement) popStack()).getAsString();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asString;
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() {
        if (this.stackSize == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objPeekStack = peekStack();
        if (objPeekStack instanceof Iterator) {
            boolean z = this.stack[this.stackSize - 2] instanceof JsonObject;
            Iterator it = (Iterator) objPeekStack;
            if (it.hasNext()) {
                if (z) {
                    return JsonToken.NAME;
                }
                push(it.next());
                return peek();
            }
            if (z) {
                return JsonToken.END_OBJECT;
            }
            return JsonToken.END_ARRAY;
        }
        if (objPeekStack instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objPeekStack instanceof JsonArray) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objPeekStack instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) objPeekStack;
            if (jsonPrimitive.isString()) {
                return JsonToken.STRING;
            }
            if (jsonPrimitive.isBoolean()) {
                return JsonToken.BOOLEAN;
            }
            if (jsonPrimitive.isNumber()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objPeekStack instanceof JsonNull) {
            return JsonToken.NULL;
        }
        if (objPeekStack == SENTINEL_CLOSED) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new AssertionError();
    }

    public JsonTreeReader(JsonElement jsonElement) {
        super(UNREADABLE_READER);
        this.stack = new Object[32];
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        push(jsonElement);
    }

    public static void com_google_gson_internal_bind_JsonTreeReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_endObject(JsonTreeReader jsonTreeReader) {
        if (!GsonOptV2AB.LIZ()) {
            jsonTreeReader.com_google_gson_internal_bind_JsonTreeReader__endObject$___twin___();
            return;
        }
        GsonOptLancet.jsonTreeReader_expect(jsonTreeReader, JsonToken.END_OBJECT);
        String[] strArr = jsonTreeReader.pathNames;
        int iIntValue = Integer.valueOf(jsonTreeReader.stackSize).intValue() - 1;
        strArr[iIntValue] = null;
        Object[] objArr = jsonTreeReader.stack;
        objArr[iIntValue] = null;
        int i = iIntValue - 1;
        objArr[i] = null;
        jsonTreeReader.stackSize = Integer.valueOf(i).intValue();
        if (i > 0) {
            int[] iArr = jsonTreeReader.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    private void expect(JsonToken jsonToken) {
        if (peek() == jsonToken) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ");
        sb.append(jsonToken);
        sb.append(" but was ");
        sb.append(peek());
        sb.append(locationString());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private void push(Object obj) {
        int i = this.stackSize;
        Object[] objArr = this.stack;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.pathIndices, 0, iArr, 0, this.stackSize);
            System.arraycopy(this.pathNames, 0, strArr, 0, this.stackSize);
            this.stack = objArr2;
            this.pathIndices = iArr;
            this.pathNames = strArr;
        }
        Object[] objArr3 = this.stack;
        int i2 = this.stackSize;
        this.stackSize = i2 + 1;
        objArr3[i2] = obj;
    }

    public static void com_google_gson_internal_bind_JsonTreeReader_com_ss_android_ugc_aweme_lancet_GsonOptLancet_jsonTreeReaderSkipValue(JsonTreeReader jsonTreeReader) {
        if (!GsonOptV2AB.LIZ()) {
            jsonTreeReader.com_google_gson_internal_bind_JsonTreeReader__skipValue$___twin___();
            return;
        }
        JsonToken jsonTokenPeek = jsonTreeReader.peek();
        if (jsonTokenPeek == JsonToken.NAME) {
            jsonTreeReader.nextName();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_ARRAY) {
            jsonTreeReader.endArray();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_OBJECT) {
            jsonTreeReader.endObject();
            return;
        }
        if (jsonTokenPeek == JsonToken.END_DOCUMENT) {
            return;
        }
        Object[] objArr = jsonTreeReader.stack;
        int iIntValue = Integer.valueOf(jsonTreeReader.stackSize).intValue() - 1;
        objArr[iIntValue] = null;
        jsonTreeReader.stackSize = Integer.valueOf(iIntValue).intValue();
        if (iIntValue <= 0) {
            return;
        }
        int[] iArr = jsonTreeReader.pathIndices;
        int i = iIntValue - 1;
        iArr[i] = iArr[i] + 1;
    }
}
