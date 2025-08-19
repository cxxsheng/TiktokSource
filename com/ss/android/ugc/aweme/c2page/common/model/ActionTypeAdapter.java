package com.ss.android.ugc.aweme.c2page.common.model;

import X.InterfaceC2201071AyU;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ActionTypeAdapter extends TypeAdapter<InterfaceC2201071AyU> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final InterfaceC2201071AyU com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        JsonElement jsonElementCom_google_gson_Gson$5__read$___twin___ = TypeAdapters.JSON_ELEMENT.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader);
        Intrinsics.checkNotNull(jsonElementCom_google_gson_Gson$5__read$___twin___, "null cannot be cast to non-null type com.google.gson.JsonObject");
        JsonObject jsonObject = (JsonObject) jsonElementCom_google_gson_Gson$5__read$___twin___;
        final String asString = jsonObject.get("key").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        final int asInt = jsonObject.get("value").getAsInt();
        final String asString2 = jsonObject.get("label").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
        return new InterfaceC2201071AyU(asString, asInt, asString2) { // from class: X.0jep
            public final String a;
            public final int b;
            public final String c;

            @Override // X.InterfaceC2201071AyU
            public final String getKey() {
                return this.a;
            }

            @Override // X.InterfaceC2201071AyU
            public final String getLabel() {
                return this.c;
            }

            @Override // X.InterfaceC2201071AyU
            public final int getValue() {
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(asString, "key");
                Intrinsics.checkNotNullParameter(asString2, "label");
                this.a = asString;
                this.b = asInt;
                this.c = asString2;
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, InterfaceC2201071AyU interfaceC2201071AyU) {
        Intrinsics.checkNotNullParameter(out, "out");
        TypeAdapters.JSON_ELEMENT.write(out, GsonUtil.toJsonElement(interfaceC2201071AyU));
    }
}
