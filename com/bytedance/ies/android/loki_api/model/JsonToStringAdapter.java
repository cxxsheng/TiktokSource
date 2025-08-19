package com.bytedance.ies.android.loki_api.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JsonToStringAdapter extends TypeAdapter<String> {
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.gson.JsonElement, java.lang.String] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final String com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader reader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(reader);
        }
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
