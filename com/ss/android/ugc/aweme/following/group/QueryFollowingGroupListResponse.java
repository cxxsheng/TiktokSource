package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class QueryFollowingGroupListResponse implements Serializable {

    @SerializedName("belong_groups")
    public final List<Long> belongGroups;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("groups")
    public final List<FollowGroup> groups;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("limit")
    public final int limit;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("total")
    public final long total;

    public final QueryFollowingGroupListResponse copy(int i, String str, List<FollowGroup> list, List<Long> list2, int i2, long j, long j2, int i3) {
        return new QueryFollowingGroupListResponse(i, str, list, list2, i2, j, j2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryFollowingGroupListResponse)) {
            return false;
        }
        QueryFollowingGroupListResponse queryFollowingGroupListResponse = (QueryFollowingGroupListResponse) obj;
        return this.statusCode == queryFollowingGroupListResponse.statusCode && Intrinsics.areEqual(this.statusMsg, queryFollowingGroupListResponse.statusMsg) && Intrinsics.areEqual(this.groups, queryFollowingGroupListResponse.groups) && Intrinsics.areEqual(this.belongGroups, queryFollowingGroupListResponse.belongGroups) && this.hasMore == queryFollowingGroupListResponse.hasMore && this.cursor == queryFollowingGroupListResponse.cursor && this.total == queryFollowingGroupListResponse.total && this.limit == queryFollowingGroupListResponse.limit;
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<FollowGroup> list = this.groups;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.belongGroups;
        int iHashCode3 = (((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.hasMore) * 31;
        long j = this.cursor;
        int i2 = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.total;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.limit;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryFollowingGroupListResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", groups=");
        sb.append(this.groups);
        sb.append(", belongGroups=");
        sb.append(this.belongGroups);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getBelongGroups() {
        return this.belongGroups;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final List<FollowGroup> getGroups() {
        return this.groups;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final long getTotal() {
        return this.total;
    }

    public QueryFollowingGroupListResponse() {
        this(-1, "", new ArrayList(), new ArrayList(), 0, 0L, 0L, 0);
    }

    public QueryFollowingGroupListResponse(int i, String str, List<FollowGroup> list, List<Long> list2, int i2, long j, long j2, int i3) {
        this.statusCode = i;
        this.statusMsg = str;
        this.groups = list;
        this.belongGroups = list2;
        this.hasMore = i2;
        this.cursor = j;
        this.total = j2;
        this.limit = i3;
    }
}
