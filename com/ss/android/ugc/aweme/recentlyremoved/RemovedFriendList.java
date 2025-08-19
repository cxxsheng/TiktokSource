package com.ss.android.ugc.aweme.recentlyremoved;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes2.dex */
public final class RemovedFriendList extends BaseResponse {

    @SerializedName("user_list")
    public List<User> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("total")
    public int d;

    public final long getCursor() {
        return this.b;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final List<User> getUserList() {
        return this.a;
    }

    public final void setCursor(long j) {
        this.b = j;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }
}
