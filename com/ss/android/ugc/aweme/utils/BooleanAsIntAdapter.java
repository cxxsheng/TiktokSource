package com.ss.android.ugc.aweme.utils;

import X.C345370DZc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes53.dex */
public class BooleanAsIntAdapter extends TypeAdapter<Integer> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Integer com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = C345370DZc.LIZ[jsonTokenPeek.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return Integer.valueOf(jsonReader.nextInt());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected BOOLEAN or NUMBER but was ");
                sb.append(jsonTokenPeek);
                throw new JsonParseException(StringBuilderCache.release(sb));
            }
            jsonReader.nextNull();
            return null;
        }
        return Integer.valueOf(jsonReader.nextBoolean() ? 1 : 0);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Integer num) {
        Integer num2 = num;
        if (num2 == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(num2);
        }
    }
}
