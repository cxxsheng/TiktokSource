package com.ss.android.ugc.aweme.im.sdk.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveGroupData {

    @SerializedName("count")
    public final int liveCount;

    @SerializedName("group_user")
    public final List<LiveGroupUser> liveUsers;

    public final LiveGroupData copy(int i, List<LiveGroupUser> list) {
        return new LiveGroupData(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveGroupData)) {
            return false;
        }
        LiveGroupData liveGroupData = (LiveGroupData) obj;
        return this.liveCount == liveGroupData.liveCount && Intrinsics.areEqual(this.liveUsers, liveGroupData.liveUsers);
    }

    public int hashCode() {
        int i = this.liveCount * 31;
        List<LiveGroupUser> list = this.liveUsers;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGroupData(liveCount=");
        sb.append(this.liveCount);
        sb.append(", liveUsers=");
        sb.append(this.liveUsers);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getLiveCount() {
        return this.liveCount;
    }

    public final List<LiveGroupUser> getLiveUsers() {
        return this.liveUsers;
    }

    public LiveGroupData() {
        this(0, null);
    }

    public LiveGroupData(int i, List<LiveGroupUser> list) {
        this.liveCount = i;
        this.liveUsers = list;
    }
}
