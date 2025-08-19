package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTagSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTextSticker;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class InfiniBaseStickerDeserializer implements JsonDeserializer<InfiniBaseSticker> {
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker, java.lang.Object] */
    @Override // com.google.gson.JsonDeserializer
    public final InfiniBaseSticker deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonPrimitive asJsonPrimitive;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gsonLJ = CukaieManifest.LJ();
        JsonObject asJsonObject = json.getAsJsonObject();
        if (asJsonObject != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("sticker_type")) != null && (numValueOf = Integer.valueOf(asJsonPrimitive.getAsInt())) != null) {
            if (numValueOf.intValue() == 2019) {
                ?? FromJson = GsonProtectorUtils.fromJson(gsonLJ, (JsonElement) asJsonObject, (Class<??>) InfiniTagSticker.class);
                Intrinsics.checkNotNull(FromJson);
                return FromJson;
            }
            if (numValueOf.intValue() == 2) {
                ?? FromJson2 = GsonProtectorUtils.fromJson(gsonLJ, (JsonElement) asJsonObject, (Class<??>) InfiniTextSticker.class);
                Intrinsics.checkNotNull(FromJson2);
                return FromJson2;
            }
            if (numValueOf.intValue() == 11) {
                ?? FromJson3 = GsonProtectorUtils.fromJson(gsonLJ, (JsonElement) asJsonObject, (Class<??>) InfiniImageSticker.class);
                Intrinsics.checkNotNull(FromJson3);
                return FromJson3;
            }
            if (numValueOf.intValue() == 0) {
                ?? FromJson4 = GsonProtectorUtils.fromJson(gsonLJ, (JsonElement) asJsonObject, (Class<??>) InfiniInfoSticker.class);
                Intrinsics.checkNotNull(FromJson4);
                return FromJson4;
            }
        }
        ?? FromJson5 = GsonProtectorUtils.fromJson(gsonLJ, (JsonElement) asJsonObject, (Class<??>) InfiniBaseSticker.class);
        Intrinsics.checkNotNull(FromJson5);
        return FromJson5;
    }
}
