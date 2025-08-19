package com.bytedance.bdp.live.livecontainer.base;

import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ILivePluginMessageChannel$ILivePluginMessageCallback {
    void onError(int i, JSONObject jSONObject, Throwable th);

    void onSuccess(int i, JSONObject jSONObject);
}
