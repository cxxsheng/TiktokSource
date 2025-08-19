package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes14.dex */
public class RecentlyUserBean extends User {

    @SerializedName("red_point")
    public boolean hasRedDot;

    public final boolean getHasRedDot() {
        return this.hasRedDot;
    }

    public final void setHasRedDot(boolean z) {
        this.hasRedDot = z;
    }
}
