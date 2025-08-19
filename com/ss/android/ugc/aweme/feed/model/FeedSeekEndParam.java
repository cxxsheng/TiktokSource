package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedSeekEndParam {
    public final String sourceId;
    public final boolean success;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedSeekEndParam)) {
            return false;
        }
        FeedSeekEndParam feedSeekEndParam = (FeedSeekEndParam) obj;
        return Intrinsics.areEqual(this.sourceId, feedSeekEndParam.sourceId) && this.success == feedSeekEndParam.success;
    }

    public final int hashCode() {
        String str = this.sourceId;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.success ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSeekEndParam(sourceId=");
        sb.append(this.sourceId);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.sourceId;
    }

    public final boolean LIZIZ() {
        return this.success;
    }

    public FeedSeekEndParam(String str, boolean z) {
        this.sourceId = str;
        this.success = z;
    }
}
