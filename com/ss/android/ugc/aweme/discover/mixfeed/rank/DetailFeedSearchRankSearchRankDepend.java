package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import X.C0LNU;
import com.ss.android.ugc.aweme.commercialize.rank.IDetailFeedSearchRankDepend;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule;

/* loaded from: classes15.dex */
public final class DetailFeedSearchRankSearchRankDepend implements IDetailFeedSearchRankDepend {
    public static volatile DetailFeedSearchRankSearchRankDepend LIZ;

    public static DetailFeedSearchRankSearchRankDepend LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailFeedSearchRankSearchRankDepend.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedSearchRankSearchRankDepend();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.rank.IDetailFeedSearchRankDepend
    public final C0LNU LIZ() {
        SearchMixOutFeedRankDepend searchMixOutFeedRankDepend = SearchMixOutFeedRankDepend.a;
        SearchMixOutFeedRankModule searchMixOutFeedRankModule = SearchMixOutFeedRankDepend.b.get();
        if (searchMixOutFeedRankModule != null) {
            return searchMixOutFeedRankModule.d;
        }
        return null;
    }
}
