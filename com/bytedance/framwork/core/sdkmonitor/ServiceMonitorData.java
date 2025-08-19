package com.bytedance.framwork.core.sdkmonitor;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ServiceMonitorData {
    public JSONObject category;
    public JSONObject extrJson;
    public JSONObject metric;
    public String serviceName;
    public int status;
    public long timestamp;
    public JSONObject value;

    public ServiceMonitorData(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
        this.serviceName = str;
        this.status = i;
        this.value = jSONObject;
        this.category = jSONObject2;
        this.metric = jSONObject3;
        this.extrJson = jSONObject4;
        this.timestamp = j;
    }
}
