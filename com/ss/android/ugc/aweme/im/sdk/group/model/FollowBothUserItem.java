package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class FollowBothUserItem implements Serializable {

    @SerializedName("sec_uid")
    public String secUid;
    public Long uid;

    public final String getSecUid() {
        return this.secUid;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }
}
