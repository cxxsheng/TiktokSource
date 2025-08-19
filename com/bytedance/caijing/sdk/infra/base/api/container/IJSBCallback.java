package com.bytedance.caijing.sdk.infra.base.api.container;

import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IJSBCallback {
    void onFailed(String str, JSONObject jSONObject);

    void onStart(IJSBMethod iJSBMethod);

    void onSuccess(JSONObject jSONObject);
}
