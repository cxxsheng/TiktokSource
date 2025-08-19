package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedPkTeamTaskEndEvent {
    public final Long roomId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedPkTeamTaskEndEvent) && Intrinsics.areEqual(this.roomId, ((FeedPkTeamTaskEndEvent) obj).roomId);
    }

    public final int hashCode() {
        Long l = this.roomId;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPkTeamTaskEndEvent(roomId=");
        sb.append(this.roomId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
