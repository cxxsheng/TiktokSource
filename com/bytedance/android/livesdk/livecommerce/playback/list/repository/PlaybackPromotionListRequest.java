package com.bytedance.android.livesdk.livecommerce.playback.list.repository;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListRequest implements Serializable {
    public final String authorId;
    public final String entranceInfo;
    public String fragmentId;
    public final int limit;
    public long offset;
    public final String roomId;
    public final String sourcePage;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final void setOffset(long j) {
        this.offset = j;
    }

    public final void setFragmentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fragmentId = str;
    }

    public PlaybackPromotionListRequest(String roomId, String authorId, String sourcePage, String entranceInfo, int i, String fragmentId, long j) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(fragmentId, "fragmentId");
        this.roomId = roomId;
        this.authorId = authorId;
        this.sourcePage = sourcePage;
        this.entranceInfo = entranceInfo;
        this.limit = i;
        this.fragmentId = fragmentId;
        this.offset = j;
    }
}
