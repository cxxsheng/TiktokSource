package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class TaskListItem implements Serializable {

    @SerializedName("jump_link")
    public String jumpLink;

    @SerializedName("task_desc")
    public String taskDesc;

    @SerializedName("task_name")
    public String taskName;

    @SerializedName("task_status")
    public Integer taskStatus = 0;

    @SerializedName("task_type")
    public Integer taskType = 0;

    public final String getJumpLink() {
        return this.jumpLink;
    }

    public final String getTaskDesc() {
        return this.taskDesc;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final Integer getTaskStatus() {
        return this.taskStatus;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskName=");
        sb.append(this.taskName);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(", taskDesc=");
        sb.append(this.taskDesc);
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append(", jumpLink=");
        sb.append(this.jumpLink);
        return StringBuilderCache.release(sb);
    }

    public final void setJumpLink(String str) {
        this.jumpLink = str;
    }

    public final void setTaskDesc(String str) {
        this.taskDesc = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setTaskStatus(Integer num) {
        this.taskStatus = num;
    }

    public final void setTaskType(Integer num) {
        this.taskType = num;
    }
}
