package com.bytedance.ott.common.gson;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class JSONObjectSerializer implements JsonSerializer<JSONObject> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(JSONObject jSONObject, Type type, JsonSerializationContext jsonSerializationContext) {
        JSONObject jSONObject2 = jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        try {
            Gson gsonUtils = GsonUtils.INSTANCE.getInstance();
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            JsonObject jsonObject = (JsonObject) gsonUtils.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, JsonObject.class);
            if (jsonObject != null) {
                return jsonObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.com.gs.JSONObjectSerializer", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new JsonObject();
    }
}
