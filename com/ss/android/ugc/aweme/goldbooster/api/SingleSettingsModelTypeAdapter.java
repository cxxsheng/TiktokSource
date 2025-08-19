package com.ss.android.ugc.aweme.goldbooster.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.goldbooster_api.model.SingleSettingModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SingleSettingsModelTypeAdapter implements JsonSerializer<SingleSettingModel>, JsonDeserializer<SingleSettingModel> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(SingleSettingModel singleSettingModel, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), singleSettingModel).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    @Override // com.google.gson.JsonDeserializer
    public final SingleSettingModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            SingleSettingModel singleSettingModel = (SingleSettingModel) GsonUtil.getGson().fromJson(jsonElement, SingleSettingModel.class);
            singleSettingModel.setOriginData(new JSONObject(String.valueOf(jsonElement)));
            Intrinsics.checkNotNull(singleSettingModel);
            return singleSettingModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.api.sin26", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            throw new IllegalArgumentException("SingleSettingsModel deserialize error");
        }
    }
}
