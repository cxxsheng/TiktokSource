package com.tananaev.jsonpatch.gson;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.tananaev.jsonpatch.JsonPath;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public class JsonPathDeserializer implements JsonDeserializer<JsonPath> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public JsonPath deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return new JsonPath(jsonElement.getAsJsonPrimitive().getAsString());
    }
}
