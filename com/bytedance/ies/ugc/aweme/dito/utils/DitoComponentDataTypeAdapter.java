package com.bytedance.ies.ugc.aweme.dito.utils;

import X.C1279410jI0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DitoComponentDataTypeAdapter extends TypeAdapter<C1279410jI0> {
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0jI0, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final C1279410jI0 com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader in) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        JsonElement jsonElement = new JsonParser().parse(in);
        Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
        if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            Intrinsics.checkNotNull(asJsonObject);
            return new C1279410jI0(asJsonObject);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, C1279410jI0 c1279410jI0) throws IOException {
        C1279410jI0 c1279410jI02 = c1279410jI0;
        Intrinsics.checkNotNullParameter(out, "out");
        if (c1279410jI02 == null) {
            out.nullValue();
        } else {
            out.jsonValue(c1279410jI02.LIZ.toString());
        }
    }
}
