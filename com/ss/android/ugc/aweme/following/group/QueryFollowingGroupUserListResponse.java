package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryFollowingGroupUserListResponse implements Serializable {

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("total")
    public final int total;

    @SerializedName("user_list")
    public final List<User> userList;

    public final QueryFollowingGroupUserListResponse copy(int i, String str, List<? extends User> list, long j, int i2, int i3) {
        return new QueryFollowingGroupUserListResponse(i, str, list, j, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryFollowingGroupUserListResponse)) {
            return false;
        }
        QueryFollowingGroupUserListResponse queryFollowingGroupUserListResponse = (QueryFollowingGroupUserListResponse) obj;
        return this.statusCode == queryFollowingGroupUserListResponse.statusCode && Intrinsics.areEqual(this.statusMsg, queryFollowingGroupUserListResponse.statusMsg) && Intrinsics.areEqual(this.userList, queryFollowingGroupUserListResponse.userList) && this.cursor == queryFollowingGroupUserListResponse.cursor && this.hasMore == queryFollowingGroupUserListResponse.hasMore && this.total == queryFollowingGroupUserListResponse.total;
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<User> list = this.userList;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.cursor;
        return ((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.hasMore) * 31) + this.total;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryFollowingGroupUserListResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", userList=");
        sb.append(this.userList);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<User> getUserList() {
        return this.userList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryFollowingGroupUserListResponse(int i, String str, List<? extends User> list, long j, int i2, int i3) {
        this.statusCode = i;
        this.statusMsg = str;
        this.userList = list;
        this.cursor = j;
        this.hasMore = i2;
        this.total = i3;
    }
}
