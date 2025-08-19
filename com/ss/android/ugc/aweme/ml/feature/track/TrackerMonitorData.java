package com.ss.android.ugc.aweme.ml.feature.track;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class TrackerMonitorData {

    @SerializedName("appColdStartTime")
    public long appColdStartTime;

    @SerializedName("appStartTime")
    public long appStartTime;

    @SerializedName("exitCount")
    public int exitCount;

    @SerializedName("exitType")
    public int exitType;
    public boolean fromSaveCache;

    @SerializedName("jsonData")
    public JSONObject jsonData;

    @SerializedName("key")
    public String key;

    @SerializedName("needReportType")
    public int needReportType;

    @SerializedName("predictTime")
    public long predictTime;

    @SerializedName("waitNextRealCnt")
    public int waitNextRealCnt;

    public final long getAppColdStartTime() {
        return this.appColdStartTime;
    }

    public final long getAppStartTime() {
        return this.appStartTime;
    }

    public final int getExitCount() {
        return this.exitCount;
    }

    public final int getExitType() {
        return this.exitType;
    }

    public final boolean getFromSaveCache() {
        return this.fromSaveCache;
    }

    public final JSONObject getJsonData() {
        return this.jsonData;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getNeedReportType() {
        return this.needReportType;
    }

    public final long getPredictTime() {
        return this.predictTime;
    }

    public final int getWaitNextRealCnt() {
        return this.waitNextRealCnt;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(key:");
        sb.append(this.key);
        sb.append(", waitNextRealCnt=");
        sb.append(this.waitNextRealCnt);
        sb.append(", predictTime=");
        sb.append(this.predictTime);
        sb.append(", appStartTime=");
        sb.append(this.appStartTime);
        sb.append(", appColdStartTime=");
        sb.append(this.appColdStartTime);
        sb.append(", exitCount=");
        sb.append(this.exitCount);
        sb.append(", reportType=");
        sb.append(this.needReportType);
        sb.append(", jsonData=");
        sb.append(this.jsonData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAppColdStartTime(long j) {
        this.appColdStartTime = j;
    }

    public final void setAppStartTime(long j) {
        this.appStartTime = j;
    }

    public final void setExitCount(int i) {
        this.exitCount = i;
    }

    public final void setExitType(int i) {
        this.exitType = i;
    }

    public final void setFromSaveCache(boolean z) {
        this.fromSaveCache = z;
    }

    public final void setJsonData(JSONObject jSONObject) {
        this.jsonData = jSONObject;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setNeedReportType(int i) {
        this.needReportType = i;
    }

    public final void setPredictTime(long j) {
        this.predictTime = j;
    }

    public final void setWaitNextRealCnt(int i) {
        this.waitNextRealCnt = i;
    }
}
