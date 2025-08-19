package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CreateFollowingGroupResponse implements Serializable {

    @SerializedName("group_id")
    public final long groupId;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final CreateFollowingGroupResponse copy(int i, String str, long j) {
        return new CreateFollowingGroupResponse(i, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateFollowingGroupResponse)) {
            return false;
        }
        CreateFollowingGroupResponse createFollowingGroupResponse = (CreateFollowingGroupResponse) obj;
        return this.statusCode == createFollowingGroupResponse.statusCode && Intrinsics.areEqual(this.statusMsg, createFollowingGroupResponse.statusMsg) && this.groupId == createFollowingGroupResponse.groupId;
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.groupId;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateFollowingGroupResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public CreateFollowingGroupResponse(int i, String str, long j) {
        this.statusCode = i;
        this.statusMsg = str;
        this.groupId = j;
    }
}
