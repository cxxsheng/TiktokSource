package com.bytedance.android.livesdkapi.livetrace;

import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface ILiveGameTraceMonitor {
    void reportTraceEvent(TraceMetaWrapper traceMetaWrapper, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void reportTraceEvent(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
