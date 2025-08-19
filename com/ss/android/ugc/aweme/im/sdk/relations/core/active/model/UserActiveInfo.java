package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class UserActiveInfo implements Serializable {

    @SerializedName("last_active_time")
    public long lastActiveTime;

    @SerializedName("sec_user_id")
    public String secUid = "";

    public final long getLastActiveTime() {
        return this.lastActiveTime;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final void setLastActiveTime(long j) {
        this.lastActiveTime = j;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }
}
