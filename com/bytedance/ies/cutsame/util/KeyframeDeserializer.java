package com.bytedance.ies.cutsame.util;

import com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes50.dex */
public final class KeyframeDeserializer implements JsonDeserializer<Keyframe> {
    public static double LIZ(KeyframeDeserializer keyframeDeserializer, JsonObject jsonObject, String str) {
        keyframeDeserializer.getClass();
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return 0.0d;
        }
        return jsonElement.getAsDouble();
    }

    public static JsonObject LIZIZ(KeyframeDeserializer keyframeDeserializer, JsonObject jsonObject, String str) {
        JsonObject asJsonObject;
        JsonObject jsonObject2 = new JsonObject();
        keyframeDeserializer.getClass();
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            return asJsonObject;
        }
        return jsonObject2;
    }

    public static String LIZJ(KeyframeDeserializer keyframeDeserializer, JsonObject jsonObject, String str) {
        String asString;
        keyframeDeserializer.getClass();
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.ies.cutsameconsumer.templatemodel.AdjustKeyframe, com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.ies.cutsameconsumer.templatemodel.FilterKeyframe, com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe, com.bytedance.ies.cutsameconsumer.templatemodel.TextKeyframe] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bytedance.ies.cutsameconsumer.templatemodel.AudioKeyframe, com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe, com.bytedance.ies.cutsameconsumer.templatemodel.VideoKeyframe] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe] */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe deserialize(com.google.gson.JsonElement r30, java.lang.reflect.Type r31, com.google.gson.JsonDeserializationContext r32) {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.cutsame.util.KeyframeDeserializer.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
