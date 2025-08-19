package com.bytedance.android.shopping.inflow.theme.viewmodel;

import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ThemeFeedState implements State {
    public final List<FeedCard> feedCardList;
    public final boolean hasMore;
    public final boolean loadingMore;

    private Object[] getObjects() {
        return new Object[]{this.feedCardList, Boolean.valueOf(this.loadingMore), Boolean.valueOf(this.hasMore)};
    }

    public final ThemeFeedState copy(List<FeedCard> feedCardList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(feedCardList, "feedCardList");
        return new ThemeFeedState(feedCardList, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThemeFeedState) {
            return CheckNpe.checkEqual(((ThemeFeedState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ThemeFeedState:%s,%s,%s", getObjects());
    }

    public final List<FeedCard> getFeedCardList() {
        return this.feedCardList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    public ThemeFeedState() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, true);
    }

    public ThemeFeedState(List<FeedCard> feedCardList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(feedCardList, "feedCardList");
        this.feedCardList = feedCardList;
        this.loadingMore = z;
        this.hasMore = z2;
    }
}
