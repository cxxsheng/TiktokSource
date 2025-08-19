package com.ss.android.ugc.aweme.profile.presenter;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes2.dex */
public final class UserResponse extends BaseResponse {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("user")
    public User user;

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final User getUser() {
        return this.user;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setUser(User user) {
        this.user = user;
    }
}
