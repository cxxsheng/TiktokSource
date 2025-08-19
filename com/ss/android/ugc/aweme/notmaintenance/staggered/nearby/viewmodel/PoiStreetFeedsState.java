package com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel;

import X.C0DWW;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PoiStreetFeedsState implements State {
    public final List<Aweme> awemeList;
    public final boolean hasMore;
    public final Async<String> loadMoreListener;
    public final String pageViewCount;
    public final Async<String> refreshListener;

    public final PoiStreetFeedsState copy(boolean z, List<Aweme> list, String str, Async<String> refreshListener, Async<String> loadMoreListener) {
        Intrinsics.checkNotNullParameter(refreshListener, "refreshListener");
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        return new PoiStreetFeedsState(z, list, str, refreshListener, loadMoreListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiStreetFeedsState)) {
            return false;
        }
        PoiStreetFeedsState poiStreetFeedsState = (PoiStreetFeedsState) obj;
        return this.hasMore == poiStreetFeedsState.hasMore && Intrinsics.areEqual(this.awemeList, poiStreetFeedsState.awemeList) && Intrinsics.areEqual(this.pageViewCount, poiStreetFeedsState.pageViewCount) && Intrinsics.areEqual(this.refreshListener, poiStreetFeedsState.refreshListener) && Intrinsics.areEqual(this.loadMoreListener, poiStreetFeedsState.loadMoreListener);
    }

    public int hashCode() {
        int i = (this.hasMore ? 1231 : 1237) * 31;
        List<Aweme> list = this.awemeList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.pageViewCount;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.refreshListener.hashCode()) * 31) + this.loadMoreListener.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStreetFeedsState(hasMore=");
        sb.append(this.hasMore);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(", pageViewCount=");
        sb.append(this.pageViewCount);
        sb.append(", refreshListener=");
        sb.append(this.refreshListener);
        sb.append(", loadMoreListener=");
        sb.append(this.loadMoreListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Async<String> getLoadMoreListener() {
        return this.loadMoreListener;
    }

    public final String getPageViewCount() {
        return this.pageViewCount;
    }

    public final Async<String> getRefreshListener() {
        return this.refreshListener;
    }

    public PoiStreetFeedsState() {
        this(false, null, "", C0DWW.LIZ, C0DWW.LIZ);
    }

    public PoiStreetFeedsState(boolean z, List<Aweme> list, String str, Async<String> refreshListener, Async<String> loadMoreListener) {
        Intrinsics.checkNotNullParameter(refreshListener, "refreshListener");
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        this.hasMore = z;
        this.awemeList = list;
        this.pageViewCount = str;
        this.refreshListener = refreshListener;
        this.loadMoreListener = loadMoreListener;
    }
}
