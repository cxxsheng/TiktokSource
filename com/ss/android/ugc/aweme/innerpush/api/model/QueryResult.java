package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QueryResult {
    public static final Companion Companion = new Companion();
    public final String reason;
    public final InnerPushDisplayQueryResult result;
    public long retryTime;

    public static final class Companion {
    }

    public final String getReason() {
        return this.reason;
    }

    public final InnerPushDisplayQueryResult getResult() {
        return this.result;
    }

    public final long getRetryTime() {
        return this.retryTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.result.name());
        sb.append(", ");
        sb.append(this.reason);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setRetryTime(long j) {
        this.retryTime = j;
    }

    public QueryResult(InnerPushDisplayQueryResult result, String reason) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.result = result;
        this.reason = reason;
        this.retryTime = -1L;
    }
}
