package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class ActionExt implements Serializable {

    @SerializedName("action_title")
    public String actionTitle;

    @SerializedName("action_type")
    public Integer actionType;

    @SerializedName("jump_schema")
    public String jumpSchema;

    public final String getActionTitle() {
        return this.actionTitle;
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final void setActionTitle(String str) {
        this.actionTitle = str;
    }

    public final void setActionType(Integer num) {
        this.actionType = num;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }
}
