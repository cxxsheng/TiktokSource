package com.ss.android.ugc.aweme.minigame_impl.merge.feed.component;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class MglFeedCardTargetUser implements Serializable {

    @SerializedName("target_user_expire_time")
    public long expireTime;

    @SerializedName("is_target_user")
    public boolean isTargetUser;

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final boolean isTargetUser() {
        return this.isTargetUser;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setTargetUser(boolean z) {
        this.isTargetUser = z;
    }
}
