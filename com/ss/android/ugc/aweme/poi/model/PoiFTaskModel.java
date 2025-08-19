package com.ss.android.ugc.aweme.poi.model;

import X.C0Z3G;
import X.C888750Yn0;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.rate.api.PoiFTaskFeedApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFTaskModel extends C0Z3G<Aweme, PoiAwemeFeedResponse> {
    public final Lazy a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse == null || poiAwemeFeedResponse.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    public PoiFTaskModel() {
        new ArrayList();
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(493));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null) {
            return poiAwemeFeedResponse.getAwemes();
        }
        return new ArrayList();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length > 1 && Intrinsics.areEqual(params[1], Boolean.TRUE)) {
            i = 17;
        } else {
            i = 16;
        }
        ((PoiFTaskFeedApi) this.a.getValue()).getAwemeList(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0, i, 0, 6, "", "").continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> listEmptyList;
        int hasMore;
        ?? r4 = (PoiAwemeFeedResponse) obj;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
                int nextCursor = 0;
                if (poiAwemeFeedResponse != null) {
                    if (r4 != 0) {
                        hasMore = r4.getHasMore();
                    } else {
                        hasMore = 0;
                    }
                    poiAwemeFeedResponse.setHasMore(hasMore);
                }
                PoiAwemeFeedResponse poiAwemeFeedResponse2 = (PoiAwemeFeedResponse) this.mData;
                if (poiAwemeFeedResponse2 != null) {
                    if (r4 != 0) {
                        nextCursor = r4.getNextCursor();
                    }
                    poiAwemeFeedResponse2.setNextCursor(nextCursor);
                }
                PoiAwemeFeedResponse poiAwemeFeedResponse3 = (PoiAwemeFeedResponse) this.mData;
                if (poiAwemeFeedResponse3 != null) {
                    List<Aweme> awemes = poiAwemeFeedResponse3.getAwemes();
                    if (r4 == 0 || (listEmptyList = r4.getAwemes()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    awemes.addAll(listEmptyList);
                    return;
                }
                return;
            }
            return;
        }
        this.mData = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int i;
        int nextCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length > 1 && Intrinsics.areEqual(params[1], Boolean.TRUE)) {
            i = 17;
        } else {
            i = 16;
        }
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiFTaskFeedApi poiFTaskFeedApi = (PoiFTaskFeedApi) this.a.getValue();
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null) {
            nextCursor = poiAwemeFeedResponse.getNextCursor();
        } else {
            nextCursor = 0;
        }
        poiFTaskFeedApi.getAwemeList(zIsLocationEnabled ? 1 : 0, i, nextCursor, 6, "", "").continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }
}
