package com.ss.android.ugc.aweme.miniapp.utils;

import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class JSBResponseUtils {
    public static JSONObject getFailResponse() {
        return LIZ(0, "callHostMethod:fail", "failed", new JSONObject());
    }

    public static JSONObject getSuccessResponse() {
        return getSuccessResponse(new JSONObject());
    }

    public static JSONObject getSuccessResponse(JSONObject jSONObject) {
        return LIZ(1, "callHostMethod:ok", "success", jSONObject);
    }

    public static JSONObject LIZ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject3);
        jSONObject3.put("code", i);
        jSONObject3.put("msg", str2);
        jSONObject3.put("data", jSONObject);
        return jSONObject2;
    }
}
