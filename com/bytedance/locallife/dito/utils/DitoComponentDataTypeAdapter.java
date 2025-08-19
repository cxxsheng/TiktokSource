package com.bytedance.locallife.dito.utils;

import X.C1279420jI1;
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
public final class DitoComponentDataTypeAdapter extends TypeAdapter<C1279420jI1> {
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0jI1, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final C1279420jI1 com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader in) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        JsonElement jsonElement = new JsonParser().parse(in);
        Intrinsics.checkNotNullExpressionValue(jsonElement, "JsonParser().parse(`in`)");
        if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
            return new C1279420jI1(jsonObject);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, C1279420jI1 c1279420jI1) throws IOException {
        C1279420jI1 c1279420jI12 = c1279420jI1;
        Intrinsics.checkNotNullParameter(out, "out");
        if (c1279420jI12 == null) {
            out.nullValue();
        } else {
            out.jsonValue(c1279420jI12.LIZ.toString());
        }
    }
}
