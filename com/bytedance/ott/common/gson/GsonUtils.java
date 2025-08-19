package com.bytedance.ott.common.gson;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class GsonUtils {
    public static final GsonUtils INSTANCE = new GsonUtils();
    public static final Gson LIZ;
    public static final Gson LIZIZ;

    public final Gson getInstance() {
        return LIZ;
    }

    public final Gson getJsonInstance() {
        return LIZIZ;
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectSerializer());
        gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectDeserializer());
        gsonBuilder.addSerializationExclusionStrategy(new ExclusionStrategy() { // from class: com.bytedance.ott.common.gson.GsonUtils$instance$1
            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipClass(Class<?> cls) {
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
                Expose expose;
                if (fieldAttributes == null || (expose = (Expose) fieldAttributes.getAnnotation(Expose.class)) == null || expose.deserialize()) {
                    return false;
                }
                return true;
            }
        });
        LIZ = gsonBuilder.create();
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.registerTypeAdapter(JSONObject.class, new JSONObjectSerializer());
        gsonBuilder2.registerTypeAdapter(JSONObject.class, new JSONObjectDeserializer());
        gsonBuilder2.create();
        GsonBuilder gsonBuilder3 = new GsonBuilder();
        gsonBuilder3.registerTypeAdapter(JSONObject.class, new JSONObjectSerializer());
        gsonBuilder3.registerTypeAdapter(JSONObject.class, new JSONObjectDeserializer());
        gsonBuilder3.addSerializationExclusionStrategy(new ExclusionStrategy() { // from class: com.bytedance.ott.common.gson.GsonUtils$jsonInstance$1
            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipClass(Class<?> cls) {
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
                Expose expose;
                if (fieldAttributes == null || (expose = (Expose) fieldAttributes.getAnnotation(Expose.class)) == null || expose.deserialize()) {
                    return false;
                }
                return true;
            }
        });
        LIZIZ = gsonBuilder3.create();
    }
}
