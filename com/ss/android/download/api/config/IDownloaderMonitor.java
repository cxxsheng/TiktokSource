package com.ss.android.download.api.config;

import org.json.JSONObject;

/* loaded from: classes13.dex */
public interface IDownloaderMonitor {
    void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
