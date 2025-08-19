package com.ss.android.ugc.aweme.im.b2c.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class EPRecommendList extends BaseResponse implements Serializable {

    @SerializedName("next_cursor")
    public Long cursor;

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("total_count")
    public Integer totalCount;

    @SerializedName("user_list")
    public List<? extends User> userList;

    public final Long getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public final List<User> getUserList() {
        return this.userList;
    }

    public final void setCursor(Long l) {
        this.cursor = l;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setTotalCount(Integer num) {
        this.totalCount = num;
    }

    public final void setUserList(List<? extends User> list) {
        this.userList = list;
    }
}
