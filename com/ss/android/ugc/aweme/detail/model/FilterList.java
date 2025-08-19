package com.ss.android.ugc.aweme.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FilterList {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public Integer reason;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterList)) {
            return false;
        }
        FilterList filterList = (FilterList) obj;
        return Intrinsics.areEqual(this.awemeId, filterList.awemeId) && Intrinsics.areEqual(this.reason, filterList.reason);
    }

    public final int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.reason;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterList(awemeId=");
        sb.append(this.awemeId);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getReason() {
        return this.reason;
    }

    public FilterList() {
        this(null, 0);
    }

    public FilterList(String str, Integer num) {
        this.awemeId = str;
        this.reason = num;
    }
}
