package com.ss.android.ugc.aweme.commercialize.model.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JsonToStringAdapter extends TypeAdapter<String> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final String com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonElement jsonElement = Streams.parse(reader);
        if (jsonElement != null) {
            return jsonElement.toString();
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, String str) {
        Intrinsics.checkNotNullParameter(out, "out");
        TypeAdapters.JSON_ELEMENT.write(out, GsonProtectorUtils.parse(new JsonParser(), str));
    }
}
