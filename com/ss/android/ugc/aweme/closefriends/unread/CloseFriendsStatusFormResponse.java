package com.ss.android.ugc.aweme.closefriends.unread;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class CloseFriendsStatusFormResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public List<Object> coverStructList;

    @SerializedName("total_count_over_2")
    public boolean isTotalCountOver2;

    @SerializedName("unread_count")
    public long unreadCount;

    public final List<Object> getCoverStructList() {
        return this.coverStructList;
    }

    public final long getUnreadCount() {
        return this.unreadCount;
    }

    public final boolean isTotalCountOver2() {
        return this.isTotalCountOver2;
    }

    public final void setCoverStructList(List<Object> list) {
        this.coverStructList = list;
    }

    public final void setTotalCountOver2(boolean z) {
        this.isTotalCountOver2 = z;
    }

    public final void setUnreadCount(long j) {
        this.unreadCount = j;
    }
}
