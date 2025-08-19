package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ServiceEntranceExtra implements Serializable {
    public boolean hasJoinedGroup;

    @SerializedName("joinable_group_id_list")
    public final List<String> joinableGroupIdList;

    public final ServiceEntranceExtra copy(List<String> list, boolean z) {
        return new ServiceEntranceExtra(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceEntranceExtra)) {
            return false;
        }
        ServiceEntranceExtra serviceEntranceExtra = (ServiceEntranceExtra) obj;
        return Intrinsics.areEqual(this.joinableGroupIdList, serviceEntranceExtra.joinableGroupIdList) && this.hasJoinedGroup == serviceEntranceExtra.hasJoinedGroup;
    }

    public int hashCode() {
        List<String> list = this.joinableGroupIdList;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.hasJoinedGroup ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceEntranceExtra(joinableGroupIdList=");
        sb.append(this.joinableGroupIdList);
        sb.append(", hasJoinedGroup=");
        sb.append(this.hasJoinedGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasJoinedGroup() {
        return this.hasJoinedGroup;
    }

    public final List<String> getJoinableGroupIdList() {
        return this.joinableGroupIdList;
    }

    public ServiceEntranceExtra() {
        this(null, false);
    }

    public final void setHasJoinedGroup(boolean z) {
        this.hasJoinedGroup = z;
    }

    public ServiceEntranceExtra(List<String> list, boolean z) {
        this.joinableGroupIdList = list;
        this.hasJoinedGroup = z;
    }
}
