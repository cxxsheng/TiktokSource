package com.bytedance.android.livesdkapi.openplatform;

import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface LiveOpenApiCallback {
    void onError(String str, JSONObject jSONObject);

    void onSuccess(JSONObject jSONObject);
}
