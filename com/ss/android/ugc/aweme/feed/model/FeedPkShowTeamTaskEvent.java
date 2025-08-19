package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedPkShowTeamTaskEvent {
    public final Long roomId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedPkShowTeamTaskEvent) && Intrinsics.areEqual(this.roomId, ((FeedPkShowTeamTaskEvent) obj).roomId);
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
        sb.append("FeedPkShowTeamTaskEvent(roomId=");
        sb.append(this.roomId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.roomId;
    }
}
