package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedSeekStartParam {
    public final long offset;
    public final float progress;
    public final String sourceId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedSeekStartParam)) {
            return false;
        }
        FeedSeekStartParam feedSeekStartParam = (FeedSeekStartParam) obj;
        return Intrinsics.areEqual(this.sourceId, feedSeekStartParam.sourceId) && this.offset == feedSeekStartParam.offset && Float.compare(this.progress, feedSeekStartParam.progress) == 0;
    }

    public final int hashCode() {
        String str = this.sourceId;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.offset;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.progress);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSeekStartParam(sourceId=");
        sb.append(this.sourceId);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FeedSeekStartParam(String str, long j, float f) {
        this.sourceId = str;
        this.offset = j;
        this.progress = f;
    }
}
