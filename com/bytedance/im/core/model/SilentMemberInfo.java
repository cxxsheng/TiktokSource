package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class SilentMemberInfo implements Serializable {

    @SerializedName("silent_time")
    public long silentTime;

    @SerializedName("user_id")
    public long userId;

    public long getSilentTime() {
        return this.silentTime;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setSilentTime(long j) {
        this.silentTime = j;
    }

    public void setUserId(long j) {
        this.userId = j;
    }
}
