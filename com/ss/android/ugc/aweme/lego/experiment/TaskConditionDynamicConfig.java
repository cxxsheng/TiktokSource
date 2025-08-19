package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class TaskConditionDynamicConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("groups")
    public List<String> groups;

    @SerializedName("tasks")
    public List<String> tasks;

    public static final class Companion {
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final List<String> getTasks() {
        return this.tasks;
    }

    public final void setGroups(List<String> list) {
        this.groups = list;
    }

    public final void setTasks(List<String> list) {
        this.tasks = list;
    }
}
