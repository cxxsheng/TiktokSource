package com.bytedance.caijing.sdk.infra.base.api.hybridkit;

import org.json.JSONObject;

/* loaded from: classes.dex */
public interface CJJsbCallback {
    void onFailed(String str, JSONObject jSONObject);

    void onSuccess(JSONObject jSONObject);
}
