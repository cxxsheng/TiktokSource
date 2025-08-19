package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupMemberActiveInfo implements Serializable {

    @SerializedName("active_time")
    public long lastActiveTime;

    @SerializedName("sec_uid")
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
