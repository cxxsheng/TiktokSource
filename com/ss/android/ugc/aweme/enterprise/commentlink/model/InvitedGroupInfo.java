package com.ss.android.ugc.aweme.enterprise.commentlink.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InvitedGroupInfo implements Serializable {

    @SerializedName("no_valid_groups")
    public final boolean noValidGroups;

    @SerializedName("target_group")
    public final TargetGroup targetGroup;

    public final InvitedGroupInfo copy(TargetGroup targetGroup, boolean z) {
        return new InvitedGroupInfo(targetGroup, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InvitedGroupInfo)) {
            return false;
        }
        InvitedGroupInfo invitedGroupInfo = (InvitedGroupInfo) obj;
        return Intrinsics.areEqual(this.targetGroup, invitedGroupInfo.targetGroup) && this.noValidGroups == invitedGroupInfo.noValidGroups;
    }

    public int hashCode() {
        TargetGroup targetGroup = this.targetGroup;
        return ((targetGroup == null ? 0 : targetGroup.hashCode()) * 31) + (this.noValidGroups ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvitedGroupInfo(targetGroup=");
        sb.append(this.targetGroup);
        sb.append(", noValidGroups=");
        sb.append(this.noValidGroups);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getNoValidGroups() {
        return this.noValidGroups;
    }

    public final TargetGroup getTargetGroup() {
        return this.targetGroup;
    }

    public InvitedGroupInfo() {
        this(null, false);
    }

    public InvitedGroupInfo(TargetGroup targetGroup, boolean z) {
        this.targetGroup = targetGroup;
        this.noValidGroups = z;
    }
}
