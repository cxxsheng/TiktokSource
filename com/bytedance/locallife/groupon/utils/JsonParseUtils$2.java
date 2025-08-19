package com.bytedance.locallife.groupon.utils;

import X.C0DZY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;

/* loaded from: classes53.dex */
public class JsonParseUtils$2 extends TypeAdapter<Integer> {
    /* JADX WARN: Type inference failed for: r0v20, types: [com.google.gson.JsonElement, java.lang.Integer] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Integer com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = C0DZY.LIZ[jsonTokenPeek.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        String strNextString = jsonReader.nextString();
                        try {
                            return Integer.valueOf(Integer.parseInt(strNextString));
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.groupon.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            return Integer.valueOf(Boolean.parseBoolean(strNextString) ? 1 : 0);
                        }
                    }
                    throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                }
                try {
                    return Integer.valueOf(jsonReader.nextInt());
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.groupon.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e2);
                }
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
