package com.bytedance.ug.sdk.luckydog.api.depend.container.model;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class MonitorEvent {
    public String LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;
    public int LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;

    public JSONObject getCategory() {
        return this.LIZIZ;
    }

    public JSONObject getDuration() {
        return this.LJFF;
    }

    public JSONObject getLogExtra() {
        return this.LJ;
    }

    public JSONObject getMetric() {
        return this.LIZJ;
    }

    public String getServiceName() {
        return this.LIZ;
    }

    public int getStatus() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorEvent{mServiceName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mCategory=");
        sb.append(this.LIZIZ);
        sb.append(", mMetric=");
        sb.append(this.LIZJ);
        sb.append(", mStatus=");
        sb.append(this.LIZLLL);
        sb.append(", mLogExtra=");
        sb.append(this.LJ);
        sb.append(", mDuration=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCategory(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }

    public void setDuration(JSONObject jSONObject) {
        this.LJFF = jSONObject;
    }

    public void setLogExtra(JSONObject jSONObject) {
        this.LJ = jSONObject;
    }

    public void setMetric(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    public void setServiceName(String str) {
        this.LIZ = str;
    }

    public void setStatus(int i) {
        this.LIZLLL = i;
    }
}
