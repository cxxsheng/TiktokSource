package com.ss.android.ugc.aweme.im.service.model.mango;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class MangoShareTaskInfo implements Serializable {

    @SerializedName("task_group")
    public String taskGroup;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_token")
    public String taskToken;

    public final String getTaskGroup() {
        return this.taskGroup;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final void setTaskGroup(String str) {
        this.taskGroup = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }
}
