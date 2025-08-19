package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class ScheduleInfoGroup {

    @SerializedName(alternate = {"i"}, value = "info")
    public ScheduleInfo info;

    @SerializedName(alternate = {"tl"}, value = "tasks")
    public List<String> tasks;

    public final ScheduleInfo getInfo() {
        return this.info;
    }

    public final List<String> getTasks() {
        return this.tasks;
    }

    public final void setInfo(ScheduleInfo scheduleInfo) {
        this.info = scheduleInfo;
    }

    public final void setTasks(List<String> list) {
        this.tasks = list;
    }
}
