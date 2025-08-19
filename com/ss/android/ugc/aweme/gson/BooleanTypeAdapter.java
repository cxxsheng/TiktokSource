package com.ss.android.ugc.aweme.gson;

import X.C345630Da2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes53.dex */
public final class BooleanTypeAdapter extends TypeAdapter<Boolean> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Boolean com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek;
        if (jsonReader != null) {
            jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != null) {
                int i = C345630Da2.LIZ[jsonTokenPeek.ordinal()];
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
        } else {
            jsonTokenPeek = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected BOOLEAN or NUMBER but was ");
        sb.append(jsonTokenPeek);
        throw new JsonParseException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Boolean bool) {
        Boolean bool2 = bool;
        if (bool2 == null) {
            if (jsonWriter != null) {
                jsonWriter.nullValue();
            }
        } else {
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.value(bool2.booleanValue());
        }
    }
}
