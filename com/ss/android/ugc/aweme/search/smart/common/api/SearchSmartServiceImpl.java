package com.ss.android.ugc.aweme.search.smart.common.api;

import X.C1212840hYd;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.outfeed.SearchCommonOutFeedDelegateWrapper;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.outfeed.SearchCommonOutFeedStrategy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSmartServiceImpl implements ISearchSmartService {
    public static volatile SearchSmartServiceImpl LIZIZ;
    public final SearchCommonOutFeedDelegateWrapper LIZ = new SearchCommonOutFeedDelegateWrapper();

    public static SearchSmartServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (SearchSmartServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchSmartServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.common.api.ISearchSmartService
    public final SearchCommonOutFeedDelegateWrapper LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.common.api.ISearchSmartService
    public final void LIZIZ(final C1212840hYd c1212840hYd) {
        SearchCommonOutFeedStrategy searchCommonOutFeedStrategy = new SearchCommonOutFeedStrategy(c1212840hYd);
        c1212840hYd.LIZIZ.addObserver(new LifecycleEventObserver() { // from class: X.0hYc
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    SearchCommonOutFeedDelegateWrapper searchCommonOutFeedDelegateWrapper = this.a.LIZ;
                    C1212840hYd searchSmartConfig = c1212840hYd;
                    searchCommonOutFeedDelegateWrapper.getClass();
                    Intrinsics.checkNotNullParameter(searchSmartConfig, "searchSmartConfig");
                    ((Map) searchCommonOutFeedDelegateWrapper.LIZ.getValue()).remove(searchSmartConfig);
                }
            }
        });
        SearchCommonOutFeedDelegateWrapper searchCommonOutFeedDelegateWrapper = this.LIZ;
        searchCommonOutFeedDelegateWrapper.getClass();
        ((Map) searchCommonOutFeedDelegateWrapper.LIZ.getValue()).put(c1212840hYd, searchCommonOutFeedStrategy);
    }
}
