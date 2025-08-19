package com.bytedance.android.livesdkapi.message.lazy;

import com.bytedance.android.live.base.model.message.IText;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LazyTextJsonAdapter implements JsonDeserializer<LazyText>, JsonSerializer<LazyText> {
    @Override // com.google.gson.JsonDeserializer
    public final LazyText deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        LazyText lazyText = new LazyText((byte[]) null);
        lazyText.setJsonDecoded$live_model_api_release((IText) context.deserialize(json, IText.class));
        return lazyText;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(LazyText lazyText, Type typeOfSrc, JsonSerializationContext context) {
        LazyText src = lazyText;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject serializedJson$live_model_api_release = src.getSerializedJson$live_model_api_release();
        if (serializedJson$live_model_api_release == null) {
            JsonElement jsonElementSerialize = context.serialize(src.getText());
            Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
            return jsonElementSerialize;
        }
        return serializedJson$live_model_api_release;
    }
}
