package com.ss.android.ugc.aweme.rank.impl.search.warpper;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.rank.api.search.ISearchInFeedDelegate;
import com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate;
import com.ss.android.ugc.aweme.rank.impl.search.impl.SearchInFeedPitayaStrategy;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public final class SearchInFeedDelegateWrapper implements ISearchInFeedDelegate {
    public static volatile SearchInFeedDelegateWrapper LIZJ;
    public final List<ISearchInFeedDelegate> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new SearchInFeedPitayaStrategy());
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 677));

    public static SearchInFeedDelegateWrapper LIZLLL() {
        if (LIZJ == null) {
            synchronized (SearchInFeedDelegateWrapper.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchInFeedDelegateWrapper();
                }
            }
        }
        return LIZJ;
    }

    public final List<ISearchInFeedDelegate> LJ() {
        return (List) this.LIZIZ.getValue();
    }

    public static ISearchInFeedDelegate LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchInFeedDelegate.class, false);
        if (serviceFromMap != null) {
            return (ISearchInFeedDelegate) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onDestroy() {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onFetchNewData() {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onFetchNewData();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onPause() {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void beforeFeedFetch(int i) {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).beforeFeedFetch(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onCompletedPlay(String str) {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onCompletedPlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchInFeedDelegate
    public final void onViewHolderSelected(int i) {
        Iterator<T> it = LJ().iterator();
        while (it.hasNext()) {
            ((ISearchInFeedDelegate) it.next()).onViewHolderSelected(i);
        }
    }
}
