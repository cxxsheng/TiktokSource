package com.ss.android.ugc.aweme.following.group;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DeleteFollowingGroupResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final DeleteFollowingGroupResponse copy(int i, String str) {
        return new DeleteFollowingGroupResponse(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteFollowingGroupResponse)) {
            return false;
        }
        DeleteFollowingGroupResponse deleteFollowingGroupResponse = (DeleteFollowingGroupResponse) obj;
        return this.statusCode == deleteFollowingGroupResponse.statusCode && Intrinsics.areEqual(this.statusMsg, deleteFollowingGroupResponse.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteFollowingGroupResponse(statusCode=");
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

    public DeleteFollowingGroupResponse() {
        this(-1, "");
    }

    public DeleteFollowingGroupResponse(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
