package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson;

import com.bytedance.fastgjson.FastJSONObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JSONObjectAdapter implements JsonSerializer<JSONObject>, JsonDeserializer<JSONObject> {
    public final JSONArray LIZ(JsonElement jsonElement) {
        if (!(jsonElement instanceof JsonArray)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<JsonElement> it = ((JsonArray) jsonElement).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next instanceof JsonObject) {
                jSONArray.put(LIZIZ(next));
            } else if (next instanceof JsonArray) {
                jSONArray.put(LIZ(next));
            } else if (next instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) next;
                if (jsonPrimitive.isBoolean()) {
                    jSONArray.put(jsonPrimitive.getAsBoolean());
                } else if (jsonPrimitive.isNumber()) {
                    jSONArray.put(jsonPrimitive.getAsNumber());
                } else if (jsonPrimitive.isString()) {
                    jSONArray.put(jsonPrimitive.getAsString());
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject LIZIZ(JsonElement jsonElement) throws JSONException {
        if (jsonElement instanceof JsonPrimitive) {
            return new JSONObject(jsonElement.getAsString());
        }
        if (jsonElement instanceof JsonArray) {
            return FastJSONObject.LIZIZ(jsonElement);
        }
        if (jsonElement instanceof JsonObject) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, JsonElement> entry : ((JsonObject) jsonElement).entrySet()) {
                Intrinsics.checkNotNull(entry);
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value instanceof JsonPrimitive) {
                    jSONObject.put(key, value.getAsString());
                } else if (value instanceof JsonArray) {
                    jSONObject.put(key, LIZ(value));
                } else if (value instanceof JsonObject) {
                    jSONObject.put(key, LIZIZ(value));
                }
            }
            return jSONObject;
        }
        return null;
    }

    public final JsonArray LIZJ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        JsonArray jsonArray = new JsonArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                jsonArray.add(LIZLLL((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                jsonArray.add(LIZJ((JSONArray) objOpt));
            } else if (objOpt != null) {
                jsonArray.add(new JsonPrimitive(objOpt.toString()));
            }
        }
        return jsonArray;
    }

    public final JsonObject LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                jsonObject.add(next, LIZLLL((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                jsonObject.add(next, LIZJ((JSONArray) objOpt));
            } else if (objOpt != null) {
                jsonObject.add(next, new JsonPrimitive(objOpt.toString()));
            }
        }
        return jsonObject;
    }

    @Override // com.google.gson.JsonDeserializer
    public final JSONObject deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return LIZIZ(jsonElement);
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(JSONObject jSONObject, Type type, JsonSerializationContext jsonSerializationContext) {
        return LIZLLL(jSONObject);
    }
}
