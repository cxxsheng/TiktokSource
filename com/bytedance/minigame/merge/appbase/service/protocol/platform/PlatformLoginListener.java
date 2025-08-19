package com.bytedance.minigame.merge.appbase.service.protocol.platform;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface PlatformLoginListener {
    void onLoginFail(String str);

    void onLoginSuccess(String str, JSONObject jSONObject);
}
