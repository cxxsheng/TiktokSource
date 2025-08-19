package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;

/* loaded from: classes42.dex */
public final class NetLyricContributor {
    public String filterReason;
    public UserBrief user;

    public final String getFilterReason() {
        return this.filterReason;
    }

    public final UserBrief getUser() {
        return this.user;
    }

    public final void setFilterReason(String str) {
        this.filterReason = str;
    }

    public final void setUser(UserBrief userBrief) {
        this.user = userBrief;
    }
}
