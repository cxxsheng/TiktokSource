package com.google.gson;

import X.C1277240jEV;
import X.C1277250jEW;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.lancet.MemoryOptLancet;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes21.dex */
public abstract class JsonElement implements Parcelable {
    public static final Parcelable.Creator<JsonElement> CREATOR = new C445510HSg(JsonElement.class);

    public JsonElement(Parcel parcel) {
    }

    public abstract JsonElement deepCopy();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return com_google_gson_JsonElement_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_jsonElement2String(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public JsonElement() {
    }

    public boolean isJsonArray() {
        return this instanceof JsonArray;
    }

    public boolean isJsonNull() {
        return this instanceof JsonNull;
    }

    public boolean isJsonObject() {
        return this instanceof JsonObject;
    }

    public boolean isJsonPrimitive() {
        return this instanceof JsonPrimitive;
    }

    public BigDecimal getAsBigDecimal() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public BigInteger getAsBigInteger() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean getAsBoolean() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Boolean getAsBooleanWrapper() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public byte getAsByte() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public char getAsCharacter() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double getAsDouble() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float getAsFloat() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int getAsInt() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long getAsLong() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number getAsNumber() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public short getAsShort() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String getAsString() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String com_google_gson_JsonElement__toString$___twin___() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.setLenient(true);
            Streams.write(this, jsonWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public JsonArray getAsJsonArray() {
        if (isJsonArray()) {
            return (JsonArray) this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a JSON Array: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public JsonNull getAsJsonNull() {
        if (isJsonNull()) {
            return (JsonNull) this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a JSON Null: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public JsonObject getAsJsonObject() {
        if (isJsonObject()) {
            return (JsonObject) this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a JSON Object: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public JsonPrimitive getAsJsonPrimitive() {
        if (isJsonPrimitive()) {
            return (JsonPrimitive) this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a JSON Primitive: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static String com_google_gson_JsonElement_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_jsonElement2String(JsonElement jsonElement) {
        StringBuilder sb;
        if (!((Boolean) ObjMemoryOptAB.LIZJ.getValue()).booleanValue()) {
            return jsonElement.com_google_gson_JsonElement__toString$___twin___();
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            JsonWriter jsonWriter = new JsonWriter(c1277240jEV);
            jsonWriter.setLenient(true);
            Streams.write(jsonElement, jsonWriter);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
