package com.dragon.reader.lib.monitor;

import org.json.JSONObject;

/* loaded from: classes13.dex */
public interface IReaderMonitor {
    void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void initReaderType(int i);

    void monitorSDKAssignDuration(String str, boolean z, long j);

    void monitorSDKDuration(String str, boolean z, long j);

    void monitorSDKStatus(String str, boolean z);

    void monitorSDKStatus(String str, boolean z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
