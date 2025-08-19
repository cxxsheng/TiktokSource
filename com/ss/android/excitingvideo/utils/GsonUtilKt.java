package com.ss.android.excitingvideo.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GsonUtilKt {
    public static final String toJsonString(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(GsonUtil.INSTANCE.getGson(), obj);
    }

    public static final JsonObject LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return (JsonObject) GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static final JSONObject LIZJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String jsonString = toJsonString(obj);
        if (jsonString == null || jsonString.length() <= 0) {
            return null;
        }
        return new JSONObject(jsonString);
    }

    public static final <T> T LIZ(Gson gson, String str, Class<T> cls) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        try {
            return (T) GsonProtectorUtils.fromJson(gson, str, (Class) cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.gso5", "fromJsonOrNull", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            RewardLogUtils.error("GsonUtil fromJsonOrNull error: T = &=" + cls, e);
            return null;
        }
    }
}
