package com.ss.android.ugc.aweme.feed.model;

import X.C04S1;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedPkExtendAreaClickEvent {
    public final C04S1 bundle;
    public final Long roomId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPkExtendAreaClickEvent)) {
            return false;
        }
        FeedPkExtendAreaClickEvent feedPkExtendAreaClickEvent = (FeedPkExtendAreaClickEvent) obj;
        return Intrinsics.areEqual(this.roomId, feedPkExtendAreaClickEvent.roomId) && Intrinsics.areEqual(this.bundle, feedPkExtendAreaClickEvent.bundle);
    }

    public final int hashCode() {
        Long l = this.roomId;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.bundle.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPkExtendAreaClickEvent(roomId=");
        sb.append(this.roomId);
        sb.append(", bundle=");
        sb.append(this.bundle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
