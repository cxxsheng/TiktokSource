package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AIReportRecordViewedRequest implements Serializable {

    @SerializedName("task_id")
    public final String taskId;

    public final AIReportRecordViewedRequest copy(String str) {
        return new AIReportRecordViewedRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AIReportRecordViewedRequest) && Intrinsics.areEqual(this.taskId, ((AIReportRecordViewedRequest) obj).taskId);
    }

    public int hashCode() {
        String str = this.taskId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIReportRecordViewedRequest(taskId=");
        sb.append(this.taskId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskIdImpl() {
        return this.taskId;
    }

    public AIReportRecordViewedRequest() {
        this(null);
    }

    public AIReportRecordViewedRequest(String str) {
        this.taskId = str;
    }
}
