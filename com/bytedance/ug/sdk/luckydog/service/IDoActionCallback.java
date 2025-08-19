package com.bytedance.ug.sdk.luckydog.service;

import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IDoActionCallback {
    void onFailed(int i, String str);

    void onSuccess(JSONObject jSONObject);
}
