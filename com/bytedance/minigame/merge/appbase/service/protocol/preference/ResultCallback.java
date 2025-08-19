package com.bytedance.minigame.merge.appbase.service.protocol.preference;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface ResultCallback {
    void onFailed(String str);

    void onSucceed(JSONObject jSONObject);
}
