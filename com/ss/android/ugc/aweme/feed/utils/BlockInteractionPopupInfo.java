package com.ss.android.ugc.aweme.feed.utils;

import X.C1066030djq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionPopupInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BlockInteractionPopupInfo implements Serializable {
    public final FeedBlockInteractionPopupInfo body;
    public final Source from;

    public final BlockInteractionPopupInfo copy(Source from, FeedBlockInteractionPopupInfo feedBlockInteractionPopupInfo) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new BlockInteractionPopupInfo(from, feedBlockInteractionPopupInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlockInteractionPopupInfo)) {
            return false;
        }
        BlockInteractionPopupInfo blockInteractionPopupInfo = (BlockInteractionPopupInfo) obj;
        return this.from == blockInteractionPopupInfo.from && Intrinsics.areEqual(this.body, blockInteractionPopupInfo.body);
    }

    public int hashCode() {
        int iHashCode = this.from.hashCode() * 31;
        FeedBlockInteractionPopupInfo feedBlockInteractionPopupInfo = this.body;
        return iHashCode + (feedBlockInteractionPopupInfo == null ? 0 : feedBlockInteractionPopupInfo.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockInteractionPopupInfo(from=");
        sb.append(this.from);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedBlockInteractionPopupInfo getBody() {
        return this.body;
    }

    public final Source getFrom() {
        return this.from;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlockInteractionPopupInfo(Source from, ApiServerException apiServerException) {
        this(from, C1066030djq.LIZ(apiServerException));
        Intrinsics.checkNotNullParameter(from, "from");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlockInteractionPopupInfo(Source from, Exception exc) {
        this(from, C1066030djq.LIZ(exc));
        Intrinsics.checkNotNullParameter(from, "from");
    }

    public BlockInteractionPopupInfo(Source from, FeedBlockInteractionPopupInfo feedBlockInteractionPopupInfo) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.from = from;
        this.body = feedBlockInteractionPopupInfo;
    }
}
