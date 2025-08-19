package com.ss.android.ugc.aweme.jarvis.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public class EvilMethodSetting {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("full_trace")
    public boolean fullTrace;

    @SerializedName("method_threshold")
    public int methodThreshold;

    @SerializedName("new_stack_key")
    public boolean newStackKey;

    @SerializedName("report_enable")
    public boolean reportEnable;

    @SerializedName("report_rate")
    public String reportRate;

    @SerializedName("size_limit")
    public int sizeLimit;

    public int getMethodThreshold() {
        return this.methodThreshold;
    }

    public String getReportRate() {
        return this.reportRate;
    }

    public int getSizeLimit() {
        return this.sizeLimit;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isFullTrace() {
        return this.fullTrace;
    }

    public boolean isNewStackKey() {
        return this.newStackKey;
    }

    public boolean isReportEnable() {
        return this.reportEnable;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{enable=");
        sb.append(this.enable);
        sb.append(", reportRate='");
        sb.append(this.reportRate);
        sb.append('\'');
        sb.append(", reportEnable=");
        sb.append(this.reportEnable);
        sb.append(", fullTrace=");
        sb.append(this.fullTrace);
        sb.append(", methodThreshold=");
        sb.append(this.methodThreshold);
        sb.append(", sizeLimit=");
        sb.append(this.sizeLimit);
        sb.append(", newStackKey=");
        sb.append(this.newStackKey);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public void setFullTrace(boolean z) {
        this.fullTrace = z;
    }

    public void setMethodThreshold(int i) {
        this.methodThreshold = i;
    }

    public void setNewStackKey(boolean z) {
        this.newStackKey = z;
    }

    public void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public void setReportRate(String str) {
        this.reportRate = str;
    }

    public void setSizeLimit(int i) {
        this.sizeLimit = i;
    }
}
