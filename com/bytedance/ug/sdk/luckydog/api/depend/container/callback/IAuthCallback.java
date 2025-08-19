package com.bytedance.ug.sdk.luckydog.api.depend.container.callback;

import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IAuthCallback {
    void onFailed(int i, String str);

    void onSuccess(JSONObject jSONObject);
}
