package com.ss.android.ecom.pigeon.imcloudproxy;

import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IMProxyMonitor {
    void alogd(String str, String str2, Throwable th);

    void alogi(String str, String str2, Throwable th);

    void monitorTeaEvent(String str, JSONObject jSONObject);
}
