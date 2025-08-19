package com.bytedance.bdp.live.livecontainer.sonicgame;

import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface SettingCallback {
    void onFail(String str);

    void onStatus(String str, JSONObject jSONObject);

    void onSuccess(JSONObject jSONObject);
}
