package com.ss.android.mannor.api.utils;

import X.C345920DaV;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BooleanTypeAdapter extends TypeAdapter<Boolean> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Boolean com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader == null) {
            return Boolean.FALSE;
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != null) {
            int i = C345920DaV.LIZ[jsonTokenPeek.ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (jsonReader.nextInt() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                } else {
                    jsonReader.nextNull();
                    return null;
                }
            } else {
                return Boolean.valueOf(jsonReader.nextBoolean());
            }
        }
        throw new JsonParseException(Intrinsics.stringPlus("Expected BOOLEAN or NUMBER but was ", jsonTokenPeek));
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Boolean bool) {
        Boolean bool2 = bool;
        if (jsonWriter != null) {
            if (bool2 == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(bool2.booleanValue());
            }
        }
    }
}
