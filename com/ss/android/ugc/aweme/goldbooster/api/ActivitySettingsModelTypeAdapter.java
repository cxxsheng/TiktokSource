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
import com.ss.android.ugc.aweme.goldbooster_api.model.ActivitySettingsModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ActivitySettingsModelTypeAdapter implements JsonDeserializer<ActivitySettingsModel>, JsonSerializer<ActivitySettingsModel> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(ActivitySettingsModel activitySettingsModel, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), activitySettingsModel).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    @Override // com.google.gson.JsonDeserializer
    public final ActivitySettingsModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            ActivitySettingsModel activitySettingsModel = (ActivitySettingsModel) GsonUtil.getGson().fromJson(jsonElement, ActivitySettingsModel.class);
            if (jsonElement != null) {
                activitySettingsModel.setOriginData(new JSONObject(jsonElement.toString()));
            }
            Intrinsics.checkNotNull(activitySettingsModel);
            return activitySettingsModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.api.act69", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            throw new IllegalArgumentException("ActivitySettingsModel deserialize error");
        }
    }
}
