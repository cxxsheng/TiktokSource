package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPageStayTimer {
    public Long onCreateTime;
    public Long onPrePublishStartTime;

    public PublishPageStayTimer() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishPageStayTimer)) {
            return false;
        }
        PublishPageStayTimer publishPageStayTimer = (PublishPageStayTimer) obj;
        return Intrinsics.areEqual(this.onCreateTime, publishPageStayTimer.onCreateTime) && Intrinsics.areEqual(this.onPrePublishStartTime, publishPageStayTimer.onPrePublishStartTime);
    }

    public final int hashCode() {
        Long l = this.onCreateTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.onPrePublishStartTime;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPageStayTimer(onCreateTime=");
        sb.append(this.onCreateTime);
        sb.append(", onPrePublishStartTime=");
        sb.append(this.onPrePublishStartTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.onCreateTime;
    }

    public final Long LIZIZ() {
        if (this.onCreateTime != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.onCreateTime;
            Intrinsics.checkNotNull(l);
            return Long.valueOf(jCurrentTimeMillis - l.longValue());
        }
        return null;
    }

    public final Long LIZJ() {
        if (this.onPrePublishStartTime != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.onPrePublishStartTime;
            Intrinsics.checkNotNull(l);
            return Long.valueOf(jCurrentTimeMillis - l.longValue());
        }
        return null;
    }

    public final void LIZLLL(Long l) {
        this.onCreateTime = l;
    }

    public final void LJ(Long l) {
        this.onPrePublishStartTime = l;
    }

    public PublishPageStayTimer(int i) {
        this.onCreateTime = null;
        this.onPrePublishStartTime = null;
    }
}
