package com.ss.android.ugc.aweme.tools.draft.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InfiniDraftDeserializer implements JsonDeserializer<InfiniProjectDraftData>, JsonSerializer<InfiniProjectDraftData> {
    public final Gson LIZ;

    public InfiniDraftDeserializer() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        this.LIZ = gsonBuilder.create();
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(InfiniProjectDraftData infiniProjectDraftData, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(this.LIZ, infiniProjectDraftData).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData, java.lang.Object] */
    @Override // com.google.gson.JsonDeserializer
    public final InfiniProjectDraftData deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement != null && jsonElement.isJsonObject()) {
            return GsonProtectorUtils.fromJson(this.LIZ, (JsonElement) jsonElement.getAsJsonObject(), (Type) InfiniProjectData.class);
        }
        return null;
    }
}
