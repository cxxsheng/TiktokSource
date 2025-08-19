package com.ss.android.ugc.aweme.enterprise.commentlink.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TargetGroup implements Serializable {

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("is_in_group")
    public final boolean isInGroup;

    @SerializedName("source")
    public final Integer source;

    public final TargetGroup copy(String str, Integer num, boolean z) {
        return new TargetGroup(str, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TargetGroup)) {
            return false;
        }
        TargetGroup targetGroup = (TargetGroup) obj;
        return Intrinsics.areEqual(this.groupId, targetGroup.groupId) && Intrinsics.areEqual(this.source, targetGroup.source) && this.isInGroup == targetGroup.isInGroup;
    }

    public int hashCode() {
        String str = this.groupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.source;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.isInGroup ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetGroup(groupId=");
        sb.append(this.groupId);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", isInGroup=");
        sb.append(this.isInGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final boolean isInGroup() {
        return this.isInGroup;
    }

    public TargetGroup() {
        this(null, null, false);
    }

    public TargetGroup(String str, Integer num, boolean z) {
        this.groupId = str;
        this.source = num;
        this.isInGroup = z;
    }
}
