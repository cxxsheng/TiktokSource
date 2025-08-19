package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchHistorySynchronizedDeletionManager {
    public static final SearchHistorySynchronizedDeletionManager INSTANCE = new SearchHistorySynchronizedDeletionManager();
    public static final Lazy synchronizedDeletionList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    public static boolean LIZ(ISearchHistoryManager searchHistoryManager, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(searchHistoryManager, "searchHistoryManager");
        for (ISearchHistoryManager iSearchHistoryManager : (List) synchronizedDeletionList$delegate.getValue()) {
            if (searchHistoryManager instanceof LifeMallSearchHistoryManager) {
                SearchHistoryUtils.INSTANCE.getClass();
                if (!SearchHistoryUtils.LJIILIIL(searchHistoryManager, searchEnterParam) || !SearchLifeHistorySettings.LIZ()) {
                    String key = iSearchHistoryManager.getKey();
                    searchHistoryManager.getClass();
                    if (Intrinsics.areEqual(key, "recent_history_life_mall")) {
                        return true;
                    }
                }
            }
            if (Intrinsics.areEqual(iSearchHistoryManager.getKey(), searchHistoryManager.getKey())) {
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ(ISearchHistoryManager iSearchHistoryManager, ISearchHistoryManager iSearchHistoryManager2) {
        List<SearchHistory> listLIZJ = iSearchHistoryManager.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory : listLIZJ) {
            List<SearchHistory> listLIZJ2 = iSearchHistoryManager2.LIZJ();
            Intrinsics.checkNotNull(listLIZJ2);
            for (SearchHistory searchHistory2 : listLIZJ2) {
                if (TextUtils.equals(searchHistory.LIZLLL(), searchHistory2.LIZLLL())) {
                    iSearchHistoryManager2.LIZIZ(searchHistory2);
                }
            }
        }
    }

    public static void LIZJ(ISearchHistoryManager delOriginator, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(delOriginator, "delOriginator");
        if (delOriginator instanceof CommoditySearchHistoryManager) {
            SearchHistoryUtils.INSTANCE.getClass();
            LIZIZ(delOriginator, SearchHistoryUtils.LJIIJ());
        }
        if (delOriginator instanceof GoodsTabSearchHistoryManager) {
            SearchHistoryUtils.INSTANCE.getClass();
            ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(4, null);
            Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
            LIZIZ(delOriginator, iSearchHistoryManagerLIZJ);
        }
        if (!LIZ(delOriginator, searchEnterParam)) {
            return;
        }
        List<SearchHistory> listLIZJ = delOriginator.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        for (SearchHistory searchHistory : listLIZJ) {
            INSTANCE.getClass();
            for (ISearchHistoryManager iSearchHistoryManager : (List) synchronizedDeletionList$delegate.getValue()) {
                List<SearchHistory> listLIZJ2 = iSearchHistoryManager.LIZJ();
                Intrinsics.checkNotNullExpressionValue(listLIZJ2, "getSearchHistory(...)");
                for (SearchHistory searchHistory2 : listLIZJ2) {
                    if (TextUtils.equals(searchHistory.LIZLLL(), searchHistory2.LIZLLL())) {
                        iSearchHistoryManager.LIZIZ(searchHistory2);
                    }
                }
            }
        }
        delOriginator.LJIIIZ();
    }

    public static void LIZLLL(ISearchHistoryManager delOriginator, SearchEnterParam searchEnterParam, String keyword) {
        Intrinsics.checkNotNullParameter(delOriginator, "delOriginator");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!LIZ(delOriginator, searchEnterParam)) {
            return;
        }
        for (ISearchHistoryManager iSearchHistoryManager : (List) synchronizedDeletionList$delegate.getValue()) {
            List<SearchHistory> listLIZJ = iSearchHistoryManager.LIZJ();
            Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
            for (SearchHistory searchHistory : listLIZJ) {
                if (TextUtils.equals(keyword, searchHistory.LIZLLL())) {
                    iSearchHistoryManager.LIZIZ(searchHistory);
                }
            }
        }
        delOriginator.LIZIZ(new SearchHistory(keyword, 0));
        if (delOriginator instanceof GoodsTabSearchHistoryManager) {
            SearchHistoryUtils.INSTANCE.getClass();
            ISearchHistoryManager iSearchHistoryManagerLIZJ = SearchHistoryManager.LIZJ(4, null);
            Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLIZJ, "inst(...)");
            iSearchHistoryManagerLIZJ.LIZIZ(new SearchHistory(keyword, 0));
        }
    }
}
