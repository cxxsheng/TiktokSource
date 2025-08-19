package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.C0M0H;
import X.C1232350i46;
import X.C13J7;
import X.C20187213s3;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes36.dex */
public final class OfflineCommonFeedDataExt extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean enableWhenNoNet() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZLLL = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        List<Aweme> listEmptyList;
        InterfaceC1659530tB6 feedContext;
        FeedPlayerContext feedPlayerContext;
        FeedItemList feedItemList = C20187213s3.LJ;
        if (feedItemList == null || (listEmptyList = feedItemList.getItems()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty() && (feedContext = getFeedContext()) != null && (feedPlayerContext = feedContext.feedPlayerContext()) != null && !C1232350i46.LIZ.LJIIIIZZ()) {
            C13J7.LIZ().LJJJZ(feedPlayerContext.LIZIZ.getPlaySceneID());
        }
        return listEmptyList;
    }
}
