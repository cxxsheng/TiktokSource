package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class TaskConditionInfo {

    @SerializedName("groups")
    public List<TaskCondition> groups;
    public String name;

    public final List<TaskCondition> getGroups() {
        return this.groups;
    }

    public final String getName() {
        return this.name;
    }

    public TaskConditionInfo() {
        this(null);
    }

    public final void setGroups(List<TaskCondition> list) {
        this.groups = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public TaskConditionInfo(TaskConditionInfo taskConditionInfo) {
        String str;
        if (taskConditionInfo != null) {
            str = taskConditionInfo.name;
        } else {
            str = null;
        }
        this.name = str;
        this.groups = taskConditionInfo != null ? taskConditionInfo.groups : null;
    }
}
