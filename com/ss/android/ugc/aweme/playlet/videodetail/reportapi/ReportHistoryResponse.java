package com.ss.android.ugc.aweme.playlet.videodetail.reportapi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ReportHistoryResponse {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final ReportHistoryResponse copy(int i, String str) {
        return new ReportHistoryResponse(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportHistoryResponse)) {
            return false;
        }
        ReportHistoryResponse reportHistoryResponse = (ReportHistoryResponse) obj;
        return this.statusCode == reportHistoryResponse.statusCode && Intrinsics.areEqual(this.statusMsg, reportHistoryResponse.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportHistoryResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public ReportHistoryResponse() {
        this(0, null);
    }

    public ReportHistoryResponse(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
