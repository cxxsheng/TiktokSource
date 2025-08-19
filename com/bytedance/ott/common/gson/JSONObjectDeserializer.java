package com.bytedance.ott.common.gson;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JSONObjectDeserializer implements JsonDeserializer<JSONObject> {
    @Override // com.google.gson.JsonDeserializer
    public final JSONObject deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(String.valueOf(jsonElement));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.com.gs.JSONObjectDeserializer", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }
}
