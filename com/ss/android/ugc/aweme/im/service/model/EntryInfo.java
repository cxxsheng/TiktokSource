package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class EntryInfo implements Serializable {

    @SerializedName("action_ext")
    public ActionExt actionExt;

    @SerializedName("entry_limit_ext")
    public EntryLimitExt entryLimitExt;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("status")
    public Integer status;

    @SerializedName("task_name")
    public String taskName;

    public final ActionExt getActionExt() {
        return this.actionExt;
    }

    public final EntryLimitExt getEntryLimitExt() {
        return this.entryLimitExt;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final void setActionExt(ActionExt actionExt) {
        this.actionExt = actionExt;
    }

    public final void setEntryLimitExt(EntryLimitExt entryLimitExt) {
        this.entryLimitExt = entryLimitExt;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }
}
