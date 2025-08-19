package com.bytedance.framwork.core.sdkmonitor;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CommonLogData {
    public JSONObject logData;
    public String logType;
    public long timestamp;

    public CommonLogData(String str, JSONObject jSONObject, long j) {
        this.logType = str;
        this.logData = jSONObject;
        this.timestamp = j;
    }
}
