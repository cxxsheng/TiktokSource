package com.bytedance.ies.ugc.aweme.dito.utils;

import X.C1279410jI0;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public final class DitoComponentDataDeserializer implements JsonDeserializer<C1279410jI0> {
    @Override // com.google.gson.JsonDeserializer
    public final C1279410jI0 deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
            return null;
        }
        return new C1279410jI0(asJsonObject);
    }
}
