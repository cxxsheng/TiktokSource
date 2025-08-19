package com.ss.android.ugc.aweme.miniluna.idl.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public final class NetMyUserState {

    @SerializedName("blocked_by_me")
    public boolean blockedByMe;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("is_blocked")
    public boolean isBlocked;

    @SerializedName("followed_by_me")
    public boolean isFollowed;

    public final boolean getBlockedByMe() {
        return this.blockedByMe;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final boolean isBlocked() {
        return this.isBlocked;
    }

    public final boolean isFollowed() {
        return this.isFollowed;
    }

    public final void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public final void setBlockedByMe(boolean z) {
        this.blockedByMe = z;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowed(boolean z) {
        this.isFollowed = z;
    }
}
