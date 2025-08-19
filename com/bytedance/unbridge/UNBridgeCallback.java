package com.bytedance.unbridge;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface UNBridgeCallback {
    void onFailed(int i, String str);

    void onSuccess(JSONObject jSONObject);

    void onTimeout();
}
