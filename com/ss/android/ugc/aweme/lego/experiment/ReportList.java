package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class ReportList {

    @SerializedName("keys")
    public List<String> keys;

    @SerializedName("regex")
    public List<String> regex;

    @SerializedName("tasks")
    public List<String> tasks;

    public final List<String> getKeys() {
        return this.keys;
    }

    public final List<String> getRegex() {
        return this.regex;
    }

    public final List<String> getTasks() {
        return this.tasks;
    }

    public final void setKeys(List<String> list) {
        this.keys = list;
    }

    public final void setRegex(List<String> list) {
        this.regex = list;
    }

    public final void setTasks(List<String> list) {
        this.tasks = list;
    }
}
