package com.ss.android.ugc.aweme.rank.impl.search.warpper;

import com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate;
import com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate;
import com.ss.android.ugc.aweme.rank.impl.search.impl.SearchOutFeedPitayaStrategy;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public final class SearchOutFeedDelegateWrapper implements ISearchOutFeedDelegate {
    public static volatile SearchOutFeedDelegateWrapper LIZJ;
    public final List<ISearchOutFeedDelegate> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new SearchOutFeedPitayaStrategy());
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 678));

    public static SearchOutFeedDelegateWrapper LIZJ() {
        if (LIZJ == null) {
            synchronized (SearchOutFeedDelegateWrapper.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchOutFeedDelegateWrapper();
                }
            }
        }
        return LIZJ;
    }

    public final List<ISearchOutFeedDelegate> LIZLLL() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate
    public final void LIZ() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchOutFeedDelegate) it.next()).LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate
    public final void LIZIZ() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchOutFeedDelegate) it.next()).LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onDestroy() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onFetchNewData() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onFetchNewData();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onPause() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void beforeFeedFetch(int i) {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).beforeFeedFetch(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onCompletedPlay(String str) {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ISearchMixFeedRankDelegate) it.next()).onCompletedPlay(str);
        }
    }
}
