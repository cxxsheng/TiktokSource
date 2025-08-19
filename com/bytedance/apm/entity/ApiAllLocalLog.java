package com.bytedance.apm.entity;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApiAllLocalLog extends LocalLog {
    public int front;
    public int hitRules;

    /* renamed from: net, reason: collision with root package name */
    public int f7410net;
    public long sid;
    public long trafficValue;

    public ApiAllLocalLog() {
    }

    @Override // com.bytedance.apm.entity.LocalLog
    public LocalLog setData(JSONObject jSONObject) {
        this.front = jSONObject.optInt("front");
        this.sid = jSONObject.optLong("sid");
        this.f7410net = jSONObject.optInt("network_type");
        this.hitRules = jSONObject.optInt("hit_rules");
        this.trafficValue = jSONObject.optLong("timing_totalSendBytes", 0L) + jSONObject.optLong("timing_totalReceivedBytes", 0L);
        super.setData(jSONObject);
        return this;
    }

    public ApiAllLocalLog(long j, String str, long j2, JSONObject jSONObject) {
        super(j, str, j2, jSONObject);
    }

    public ApiAllLocalLog(long j, String str, long j2, String str2) {
        super(j, str, j2, str2);
    }
}
