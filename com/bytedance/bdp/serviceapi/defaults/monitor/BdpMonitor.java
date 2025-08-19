package com.bytedance.bdp.serviceapi.defaults.monitor;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpMonitor {
    void flushBuffer();

    void flushReport();

    void monitorApiError(Long l, Long l2, String str, String str2, String str3, int i, JSONObject jSONObject);

    void monitorCommonLog(String str, JSONObject jSONObject);

    void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorSLA(Long l, Long l2, String str, String str2, String str3, int i, JSONObject jSONObject);

    void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
