package com.bytedance.ies.ugc.aweme.ttsetting;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface TTSettingJSONObjectCallback {
    void onFailed(Throwable th);

    void onSuccess(JSONObject jSONObject);
}
