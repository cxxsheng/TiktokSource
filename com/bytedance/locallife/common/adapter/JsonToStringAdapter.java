package com.bytedance.locallife.common.adapter;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;

/* loaded from: classes53.dex */
public class JsonToStringAdapter extends TypeAdapter<String> {
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.gson.JsonElement, java.lang.String] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final String com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        JsonElement jsonElement = Streams.parse(jsonReader);
        if (jsonElement != null) {
            return jsonElement.toString();
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, String str) {
        TypeAdapters.JSON_ELEMENT.write(jsonWriter, GsonProtectorUtils.parse(new JsonParser(), str));
    }
}
