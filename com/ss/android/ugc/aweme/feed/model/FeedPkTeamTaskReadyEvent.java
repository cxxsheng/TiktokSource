package com.ss.android.ugc.aweme.feed.model;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedPkTeamTaskReadyEvent {
    public final View extendArea;
    public final String pkExpandType;
    public final Long roomId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPkTeamTaskReadyEvent)) {
            return false;
        }
        FeedPkTeamTaskReadyEvent feedPkTeamTaskReadyEvent = (FeedPkTeamTaskReadyEvent) obj;
        return Intrinsics.areEqual(this.roomId, feedPkTeamTaskReadyEvent.roomId) && Intrinsics.areEqual(this.extendArea, feedPkTeamTaskReadyEvent.extendArea) && Intrinsics.areEqual(this.pkExpandType, feedPkTeamTaskReadyEvent.pkExpandType);
    }

    public final int hashCode() {
        Long l = this.roomId;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.extendArea.hashCode()) * 31;
        String str = this.pkExpandType;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPkTeamTaskReadyEvent(roomId=");
        sb.append(this.roomId);
        sb.append(", extendArea=");
        sb.append(this.extendArea);
        sb.append(", pkExpandType=");
        sb.append(this.pkExpandType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FeedPkTeamTaskReadyEvent(View extendArea, String str, Long l) {
        Intrinsics.checkNotNullParameter(extendArea, "extendArea");
        this.roomId = l;
        this.extendArea = extendArea;
        this.pkExpandType = str;
    }
}
