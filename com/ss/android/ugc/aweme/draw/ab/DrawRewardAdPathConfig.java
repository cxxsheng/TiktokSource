package com.ss.android.ugc.aweme.draw.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("draw_reward_ad_path_config")
/* loaded from: classes.dex */
public final class DrawRewardAdPathConfig {

    @Group(isDefault = true, value = "默认")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DrawRewardAdPathConfig$value$2) new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.draw.ab.DrawRewardAdPathConfig$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [com.google.gson.JsonElement] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            JsonObject jsonObject = DrawRewardAdPathConfig.LIZ;
            ?? r0 = (JsonElement) aBManager.getValueSafely(true, "draw_reward_ad_path_config", 31744, JsonObject.class, jsonObject);
            if (r0 == 0) {
                JsonObject jsonObject2 = DrawRewardAdPathConfig.LIZ;
            } else {
                jsonObject = r0;
            }
            Type type = new TypeToken<Map<String, ? extends String>>() { // from class: X.01eU
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                Object objFromJson = new Gson().fromJson(jsonObject, type);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (Map) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dra3.ab.DrawRewardAdPathConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return linkedHashMap;
            }
        }
    });
}
