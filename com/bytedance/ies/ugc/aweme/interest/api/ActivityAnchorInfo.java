package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ActivityAnchorInfo implements Serializable {

    @SerializedName("anchor_id")
    public final String anchorId;

    @SerializedName("anchor_name")
    public final String anchorName;

    @SerializedName("anchor_type")
    public final long anchorType;

    public final ActivityAnchorInfo copy(long j, String str, String str2) {
        return new ActivityAnchorInfo(j, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityAnchorInfo)) {
            return false;
        }
        ActivityAnchorInfo activityAnchorInfo = (ActivityAnchorInfo) obj;
        return this.anchorType == activityAnchorInfo.anchorType && Intrinsics.areEqual(this.anchorId, activityAnchorInfo.anchorId) && Intrinsics.areEqual(this.anchorName, activityAnchorInfo.anchorName);
    }

    public int hashCode() {
        long j = this.anchorType;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.anchorId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.anchorName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityAnchorInfo(anchorType=");
        sb.append(this.anchorType);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", anchorName=");
        sb.append(this.anchorName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorName() {
        return this.anchorName;
    }

    public final long getAnchorType() {
        return this.anchorType;
    }

    public ActivityAnchorInfo() {
        this(0L, null, null);
    }

    public ActivityAnchorInfo(long j, String str, String str2) {
        this.anchorType = j;
        this.anchorId = str;
        this.anchorName = str2;
    }
}
