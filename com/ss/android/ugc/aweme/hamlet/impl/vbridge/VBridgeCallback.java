package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface VBridgeCallback {
    void onFailed(int i, String str);

    void onSuccess(JSONObject jSONObject);

    void onTimeout();
}
