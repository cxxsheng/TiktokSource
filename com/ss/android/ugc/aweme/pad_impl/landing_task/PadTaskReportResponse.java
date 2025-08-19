package com.ss.android.ugc.aweme.pad_impl.landing_task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PadTaskReportResponse {

    @SerializedName("status_code")
    public int status_code;

    @SerializedName("status_msg")
    public String status_msg;

    @SerializedName("task_info")
    public PadTaskInfo taskInfo;

    public final PadTaskReportResponse copy(int i, String str, PadTaskInfo padTaskInfo) {
        return new PadTaskReportResponse(i, str, padTaskInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadTaskReportResponse)) {
            return false;
        }
        PadTaskReportResponse padTaskReportResponse = (PadTaskReportResponse) obj;
        return this.status_code == padTaskReportResponse.status_code && Intrinsics.areEqual(this.status_msg, padTaskReportResponse.status_msg) && Intrinsics.areEqual(this.taskInfo, padTaskReportResponse.taskInfo);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.status_msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        PadTaskInfo padTaskInfo = this.taskInfo;
        return iHashCode + (padTaskInfo != null ? padTaskInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadTaskReportResponse(status_code=");
        sb.append(this.status_code);
        sb.append(", status_msg=");
        sb.append(this.status_msg);
        sb.append(", taskInfo=");
        sb.append(this.taskInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public final PadTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public PadTaskReportResponse() {
        this(0, null, null);
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public final void setTaskInfo(PadTaskInfo padTaskInfo) {
        this.taskInfo = padTaskInfo;
    }

    public PadTaskReportResponse(int i, String str, PadTaskInfo padTaskInfo) {
        this.status_code = i;
        this.status_msg = str;
        this.taskInfo = padTaskInfo;
    }
}
