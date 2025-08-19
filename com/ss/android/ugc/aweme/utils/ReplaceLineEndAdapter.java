package com.ss.android.ugc.aweme.utils;

import X.C1290810jaO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes21.dex */
public class ReplaceLineEndAdapter extends TypeAdapter<String> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final String com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = C1290810jaO.LIZ[jsonTokenPeek.ordinal()];
        if (i != 1) {
            if (i == 2) {
                String strNextString = jsonReader.nextString();
                if (strNextString.contains("\r\n")) {
                    return strNextString.replaceAll("\r\n", "\n");
                }
                return strNextString;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expect STRING, but got ");
            sb.append(jsonTokenPeek.name());
            sb.append(" at ");
            sb.append(jsonReader.getPath());
            throw new JsonSyntaxException(StringBuilderCache.release(sb));
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, String str) {
        jsonWriter.value(str);
    }
}
