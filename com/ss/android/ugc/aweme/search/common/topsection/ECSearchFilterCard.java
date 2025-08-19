package com.ss.android.ugc.aweme.search.common.topsection;

import X.C1188040gud;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.WordInfo;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchFilterCard {
    public static final /* synthetic */ int LJ = 0;
    public C1188040gud LIZ;
    public FilterSelectStatusViewModel LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 829));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 828));

    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity, ItemMobParam itemMobParam) {
        SelectInfo selectInfo;
        String str;
        String imprId;
        String queryId;
        String str2;
        String str3;
        String str4;
        WordInfo wordInfo;
        WordInfo wordInfo2;
        FilterSelectStatusViewModel filterSelectStatusViewModel = this.LIZIZ;
        if (filterSelectStatusViewModel != null) {
            filterSelectStatusViewModel.c = (WeakReference) this.LIZJ.getValue();
        }
        C1188040gud c1188040gud = this.LIZ;
        if (c1188040gud != null) {
            c1188040gud.LJJIJIIJIL(searchAggregateCommodity);
        }
        if (!Intrinsics.areEqual(searchAggregateCommodity.isPreBindData(), Boolean.TRUE) && (selectInfo = searchAggregateCommodity.getSelectInfo()) != null && selectInfo.getWordInfo() != null) {
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            String str5 = null;
            if (itemMobParam != null) {
                str = itemMobParam.LJIIL;
            } else {
                str = null;
            }
            trendingShowMobEvent.LJJIIZ(str);
            SelectInfo selectInfo2 = searchAggregateCommodity.getSelectInfo();
            if (selectInfo2 != null && (wordInfo2 = selectInfo2.getWordInfo()) != null) {
                imprId = wordInfo2.getImprId();
            } else {
                imprId = null;
            }
            trendingShowMobEvent.LJJIII(imprId);
            SelectInfo selectInfo3 = searchAggregateCommodity.getSelectInfo();
            if (selectInfo3 != null && (wordInfo = selectInfo3.getWordInfo()) != null) {
                queryId = wordInfo.getQueryId();
            } else {
                queryId = null;
            }
            trendingShowMobEvent.LJJIJL(queryId);
            trendingShowMobEvent.LJJJ("filter_search_words_bar");
            if (itemMobParam != null) {
                str2 = itemMobParam.LJII;
            } else {
                str2 = null;
            }
            trendingShowMobEvent.LJJ(str2);
            if (itemMobParam != null) {
                str3 = itemMobParam.LJFF;
            } else {
                str3 = null;
            }
            trendingShowMobEvent.LJJIIZI(str3);
            if (itemMobParam != null) {
                str4 = itemMobParam.LJFF;
            } else {
                str4 = null;
            }
            trendingShowMobEvent.LJJIJLIJ(str4);
            if (itemMobParam != null) {
                str5 = itemMobParam.LJJLIIIJJI;
            }
            trendingShowMobEvent.LJJIJIIJI(str5);
            trendingShowMobEvent.post();
        }
    }
}
