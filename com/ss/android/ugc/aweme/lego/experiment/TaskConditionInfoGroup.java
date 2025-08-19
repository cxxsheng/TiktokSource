package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class TaskConditionInfoGroup {

    @SerializedName("info")
    public TaskConditionInfo info;

    @SerializedName("tasks")
    public List<String> tasks;

    public final TaskConditionInfo getInfo() {
        return this.info;
    }

    public final List<String> getTasks() {
        return this.tasks;
    }

    public final void setInfo(TaskConditionInfo taskConditionInfo) {
        this.info = taskConditionInfo;
    }

    public final void setTasks(List<String> list) {
        this.tasks = list;
    }
}
