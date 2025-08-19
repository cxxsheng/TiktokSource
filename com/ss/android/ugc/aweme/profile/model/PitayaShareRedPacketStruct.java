package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class PitayaShareRedPacketStruct implements Serializable {

    @SerializedName("task_status")
    public int taskStatus;

    @SerializedName("task_type")
    public int taskType;

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("\n [taskStatus=");
        sb.append(this.taskStatus);
        sb.append(",taskType=");
        sb.append(this.taskType);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setTaskStatus(int i) {
        this.taskStatus = i;
    }

    public final void setTaskType(int i) {
        this.taskType = i;
    }
}
