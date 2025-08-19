package com.ss.android.downloadlib.addownload;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IDownloadContentProviderCallback {
    void onFail(JSONObject jSONObject);

    void onSuccess(JSONObject jSONObject);
}
