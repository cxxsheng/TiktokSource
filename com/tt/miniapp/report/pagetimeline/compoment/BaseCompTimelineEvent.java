package com.tt.miniapp.report.pagetimeline.compoment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class BaseCompTimelineEvent {
    public final String routeId;
    public long timestamp;
    public final CompTimelineType type;

    public final String getRouteId() {
        return this.routeId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final CompTimelineType getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(this.routeId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public BaseCompTimelineEvent(String routeId, CompTimelineType type) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.routeId = routeId;
        this.type = type;
        this.timestamp = System.currentTimeMillis();
    }
}
