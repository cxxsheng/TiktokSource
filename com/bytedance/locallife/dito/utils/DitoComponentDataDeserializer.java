package com.bytedance.locallife.dito.utils;

import X.C1279420jI1;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public final class DitoComponentDataDeserializer implements JsonDeserializer<C1279420jI1> {
    @Override // com.google.gson.JsonDeserializer
    public final C1279420jI1 deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
            return null;
        }
        return new C1279420jI1(asJsonObject);
    }
}
