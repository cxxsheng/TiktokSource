package com.ss.android.ugc.aweme.feed.model.live;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class AppointmentUserItem {

    @SerializedName("user")
    public IBaseUser user;

    public final IBaseUser LIZ() {
        return this.user;
    }

    public final void LIZIZ(IBaseUser iBaseUser) {
        this.user = iBaseUser;
    }
}
