package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RandomGroupMemberInfo extends ImSocialBaseData {

    @SerializedName("group_member_count")
    public int groupMemberCount;

    @SerializedName("random_uid_list")
    public List<String> randomUidList;

    public final RandomGroupMemberInfo copy(int i, List<String> list) {
        return new RandomGroupMemberInfo(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RandomGroupMemberInfo)) {
            return false;
        }
        RandomGroupMemberInfo randomGroupMemberInfo = (RandomGroupMemberInfo) obj;
        return this.groupMemberCount == randomGroupMemberInfo.groupMemberCount && Intrinsics.areEqual(this.randomUidList, randomGroupMemberInfo.randomUidList);
    }

    public int hashCode() {
        int i = this.groupMemberCount * 31;
        List<String> list = this.randomUidList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RandomGroupMemberInfo(groupMemberCount=");
        sb.append(this.groupMemberCount);
        sb.append(", randomUidList=");
        sb.append(this.randomUidList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final List<String> getRandomUidList() {
        return this.randomUidList;
    }

    public RandomGroupMemberInfo() {
        this(0, null);
    }

    public final void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public final void setRandomUidList(List<String> list) {
        this.randomUidList = list;
    }

    public RandomGroupMemberInfo(int i, List<String> list) {
        this.groupMemberCount = i;
        this.randomUidList = list;
    }
}
