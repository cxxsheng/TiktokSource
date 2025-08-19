package com.bytedance.android.shopping.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Extra {

    @SerializedName("enter_time")
    public final String enterTime;

    @SerializedName("logid")
    public final String requestId;

    public final Extra copy(String str, String str2) {
        return new Extra(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Extra)) {
            return false;
        }
        Extra extra = (Extra) obj;
        return Intrinsics.areEqual(this.enterTime, extra.enterTime) && Intrinsics.areEqual(this.requestId, extra.requestId);
    }

    public int hashCode() {
        String str = this.enterTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(enterTime=");
        sb.append(this.enterTime);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterTime() {
        return this.enterTime;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public Extra() {
        this(null, null);
    }

    public Extra(String str, String str2) {
        this.enterTime = str;
        this.requestId = str2;
    }
}
