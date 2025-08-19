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
public class JsonParseUtils$1 extends TypeAdapter<Boolean> {
    /* JADX WARN: Type inference failed for: r0v18, types: [com.google.gson.JsonElement, java.lang.Boolean] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Boolean com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = C0DZY.LIZ[jsonTokenPeek.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString()));
                    }
                    throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                }
                try {
                    if (jsonReader.nextInt() == 0) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.groupon.ut.JsonParseUtils$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.nextNull();
            return null;
        }
        return Boolean.valueOf(jsonReader.nextBoolean());
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Boolean bool) {
        Boolean bool2 = bool;
        if (bool2 == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(bool2);
        }
    }
}
