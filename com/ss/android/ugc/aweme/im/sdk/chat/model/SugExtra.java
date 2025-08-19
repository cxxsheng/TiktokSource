package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class SugExtra implements Serializable {

    @SerializedName("biz_id")
    public String bizId;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("sug_type")
    public String sugType;

    @SerializedName("task_id")
    public String taskId;

    public final String getBizId() {
        return this.bizId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getSugType() {
        return this.sugType;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final void setBizId(String str) {
        this.bizId = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setSugType(String str) {
        this.sugType = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }
}
