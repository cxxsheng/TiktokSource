package com.bytedance.bdp.appbase.service.protocol.download;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface DownloadCallback {
    void onDownloadTaskStateChanged(String str, JSONObject jSONObject);

    void onFailure(int i, String str);

    void onSuccess(JSONObject jSONObject);
}
