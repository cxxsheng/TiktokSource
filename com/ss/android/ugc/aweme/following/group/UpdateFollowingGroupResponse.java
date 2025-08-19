package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UpdateFollowingGroupResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final UpdateFollowingGroupResponse copy(int i, String str) {
        return new UpdateFollowingGroupResponse(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateFollowingGroupResponse)) {
            return false;
        }
        UpdateFollowingGroupResponse updateFollowingGroupResponse = (UpdateFollowingGroupResponse) obj;
        return this.statusCode == updateFollowingGroupResponse.statusCode && Intrinsics.areEqual(this.statusMsg, updateFollowingGroupResponse.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateFollowingGroupResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public UpdateFollowingGroupResponse() {
        this(-1, "");
    }

    public UpdateFollowingGroupResponse(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
