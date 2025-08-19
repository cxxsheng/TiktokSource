package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowGroup implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("id")
    public final long groupId;

    @SerializedName("member_count")
    public final int memberCount;

    @SerializedName("name")
    public String name;

    @SerializedName("user_list")
    public final List<User> userList;

    public final FollowGroup copy(long j, String str, String str2, int i, List<User> list) {
        return new FollowGroup(j, str, str2, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowGroup)) {
            return false;
        }
        FollowGroup followGroup = (FollowGroup) obj;
        return this.groupId == followGroup.groupId && Intrinsics.areEqual(this.name, followGroup.name) && Intrinsics.areEqual(this.desc, followGroup.desc) && this.memberCount == followGroup.memberCount && Intrinsics.areEqual(this.userList, followGroup.userList);
    }

    public int hashCode() {
        long j = this.groupId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.memberCount) * 31;
        List<User> list = this.userList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowGroup(groupId=");
        sb.append(this.groupId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", memberCount=");
        sb.append(this.memberCount);
        sb.append(", userList=");
        sb.append(this.userList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final int getMemberCount() {
        return this.memberCount;
    }

    public final String getName() {
        return this.name;
    }

    public final List<User> getUserList() {
        return this.userList;
    }

    public FollowGroup() {
        this(0L, "", "", 0, new ArrayList());
    }

    public final void setName(String str) {
        this.name = str;
    }

    public FollowGroup(long j, String str, String str2, int i, List<User> list) {
        this.groupId = j;
        this.name = str;
        this.desc = str2;
        this.memberCount = i;
        this.userList = list;
    }
}
