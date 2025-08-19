package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public class ShareItemOrderBean {

    @SerializedName("action_id")
    public String actionId;

    @SerializedName("action_name")
    public String actionName;

    @SerializedName("idx")
    public int idx;

    public String getActionId() {
        return this.actionId;
    }

    public String getActionName() {
        return this.actionName;
    }

    public int getIdx() {
        return this.idx;
    }

    public void setActionId(String str) {
        this.actionId = str;
    }

    public void setActionName(String str) {
        this.actionName = str;
    }

    public void setIdx(int i) {
        this.idx = i;
    }
}
