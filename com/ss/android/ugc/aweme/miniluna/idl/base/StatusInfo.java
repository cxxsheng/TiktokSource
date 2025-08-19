package com.ss.android.ugc.aweme.miniluna.idl.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class StatusInfo {

    @SerializedName("error_detail")
    public String errorDetail = "";

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("now")
    public Long now = 0L;

    @SerializedName("log_id")
    public String logId = "";

    @SerializedName("ab_param")
    public String abParam = "";

    public final String getAbParam() {
        return this.abParam;
    }

    public final String getErrorDetail() {
        return this.errorDetail;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final Long getNow() {
        return this.now;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{errorDetail:");
        sb.append(this.errorDetail);
        sb.append(", statusMsg:");
        sb.append(this.statusMsg);
        sb.append(", now:");
        sb.append(this.now);
        sb.append(", logId:");
        sb.append(this.logId);
        sb.append(", abParam:");
        sb.append(this.abParam);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAbParam(String str) {
        this.abParam = str;
    }

    public final void setErrorDetail(String str) {
        this.errorDetail = str;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setNow(Long l) {
        this.now = l;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
