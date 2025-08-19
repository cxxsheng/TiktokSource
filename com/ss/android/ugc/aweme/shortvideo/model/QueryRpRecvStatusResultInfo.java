package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QueryRpRecvStatusResultInfo {

    @SerializedName("amount")
    public final int amount;

    @SerializedName("redirect_url")
    public final String nextUrl;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryRpRecvStatusResultInfo)) {
            return false;
        }
        QueryRpRecvStatusResultInfo queryRpRecvStatusResultInfo = (QueryRpRecvStatusResultInfo) obj;
        return this.amount == queryRpRecvStatusResultInfo.amount && Intrinsics.areEqual(this.nextUrl, queryRpRecvStatusResultInfo.nextUrl);
    }

    public final int hashCode() {
        int i = this.amount * 31;
        String str = this.nextUrl;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryRpRecvStatusResultInfo(amount=");
        sb.append(this.amount);
        sb.append(", nextUrl=");
        sb.append(this.nextUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public QueryRpRecvStatusResultInfo() {
        this(-1, null);
    }

    public QueryRpRecvStatusResultInfo(int i, String str) {
        this.amount = i;
        this.nextUrl = str;
    }
}
