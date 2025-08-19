package com.bytedance.bdp.serviceapi.hostimpl.aweme;

import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface InstallPluginCallback {
    void onFail(JSONObject jSONObject);

    void onSuccess(JSONObject jSONObject);
}
