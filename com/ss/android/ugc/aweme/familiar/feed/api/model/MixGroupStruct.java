package com.ss.android.ugc.aweme.familiar.feed.api.model;

import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixGroupStruct extends StoryGroupStruct {
    public long endEpisode;
    public boolean fixedTotalCount;
    public int mixInitPosition;
    public int mixTotalCount;
    public boolean pagingEnabled;
    public String recommendAwemeId;
    public long startEpisode;

    public final long getEndEpisode() {
        return this.endEpisode;
    }

    public final boolean getFixedTotalCount() {
        return this.fixedTotalCount;
    }

    public final int getMixInitPosition() {
        return this.mixInitPosition;
    }

    public final int getMixTotalCount() {
        return this.mixTotalCount;
    }

    public final boolean getPagingEnabled() {
        return this.pagingEnabled;
    }

    public final String getRecommendAwemeId() {
        return this.recommendAwemeId;
    }

    public final long getStartEpisode() {
        return this.startEpisode;
    }

    public MixGroupStruct() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, 0);
    }

    public final void setEndEpisode(long j) {
        this.endEpisode = j;
    }

    public final void setFixedTotalCount(boolean z) {
        this.fixedTotalCount = z;
    }

    public final void setMixInitPosition(int i) {
        this.mixInitPosition = i;
    }

    public final void setMixTotalCount(int i) {
        this.mixTotalCount = i;
    }

    public final void setPagingEnabled(boolean z) {
        this.pagingEnabled = z;
    }

    public final void setRecommendAwemeId(String str) {
        this.recommendAwemeId = str;
    }

    public final void setStartEpisode(long j) {
        this.startEpisode = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixGroupStruct(List<? extends StoryStruct> storyList, int i, int i2) {
        super(storyList, i, i2);
        Intrinsics.checkNotNullParameter(storyList, "storyList");
        this.recommendAwemeId = "";
    }
}
