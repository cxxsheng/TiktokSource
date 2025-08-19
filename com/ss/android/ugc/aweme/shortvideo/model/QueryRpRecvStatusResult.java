package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QueryRpRecvStatusResult {

    @SerializedName("data")
    public final QueryRpRecvStatusResultInfo data;

    @SerializedName("status_code")
    public final int statusCode;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryRpRecvStatusResult)) {
            return false;
        }
        QueryRpRecvStatusResult queryRpRecvStatusResult = (QueryRpRecvStatusResult) obj;
        return Intrinsics.areEqual(this.data, queryRpRecvStatusResult.data) && this.statusCode == queryRpRecvStatusResult.statusCode;
    }

    public final int hashCode() {
        QueryRpRecvStatusResultInfo queryRpRecvStatusResultInfo = this.data;
        return ((queryRpRecvStatusResultInfo == null ? 0 : queryRpRecvStatusResultInfo.hashCode()) * 31) + this.statusCode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryRpRecvStatusResult(data=");
        sb.append(this.data);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public QueryRpRecvStatusResult() {
        this(null, 0);
    }

    public QueryRpRecvStatusResult(QueryRpRecvStatusResultInfo queryRpRecvStatusResultInfo, int i) {
        this.data = queryRpRecvStatusResultInfo;
        this.statusCode = i;
    }
}
