package com.ss.android.ugc.aweme.gsonopt;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes53.dex */
public abstract class BaseAdapter<T> extends TypeAdapter<T> {
    public abstract void LIZ();

    public abstract void LIZIZ();

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, T t2) {
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final T com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        LIZ();
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                jsonReader.nextName();
                LIZIZ();
                jsonReader.skipValue();
            }
            jsonReader.endObject();
            return null;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gsonopt.BaseAdapter", "rea", "java/lang/IllegalStateException", ProfileManager.VERSION);
            throw new JsonSyntaxException(e);
        }
    }
}
