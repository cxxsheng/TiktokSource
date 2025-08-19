package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifeMallSearchHistoryManager extends NormalSearchHistoryManager {
    public static final LifeMallSearchHistoryManager INSTANCE = new LifeMallSearchHistoryManager();

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final String LJIILIIL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final void LJIJJ(SearchHistory searchHistory) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return "recent_history_life_mall";
    }

    public final void LJJIFFI() {
        for (SearchHistory searchHistory : this.currentUserLocalHistory) {
            Intrinsics.checkNotNull(searchHistory);
            LJJII(searchHistory);
        }
    }

    public final SearchHistory LJJIII(SearchHistory searchHistory) {
        Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
        for (SearchHistory searchHistory2 : this.currentUserLocalHistory) {
            if (Intrinsics.areEqual(searchHistory2, searchHistory)) {
                return searchHistory2;
            }
        }
        return null;
    }

    public final void LJJII(SearchHistory history) {
        List<String> arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(history, "history");
        SearchHistory searchHistoryLJJIII = LJJIII(history);
        if (searchHistoryLJJIII == null || (arrayList = searchHistoryLJJIII.LJ()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (arrayList = CollectionsKt__CollectionsKt.mutableListOf("aweme_lifeservice_mall")) != null) {
            arrayList.remove("aweme_lifeservice_mall");
            if (arrayList.isEmpty()) {
                LIZIZ(history);
            }
        }
    }

    public final List<SearchHistory> LJJIIJ(SearchEnterParam searchEnterParam) {
        List<String> listLJ;
        if (searchEnterParam == null) {
            return new ArrayList();
        }
        List<SearchHistory> listLIZJ = LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        SearchHistoryUtils.INSTANCE.getClass();
        if (SearchHistoryUtils.LJIILJJIL(searchEnterParam)) {
            return listLIZJ;
        }
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            SearchHistory searchHistory = (SearchHistory) it.next();
            SearchHistoryUtils.INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
            if (searchHistory.LJ() != null && ((listLJ = searchHistory.LJ()) == null || listLJ.size() != 0)) {
                List<String> listLJ2 = searchHistory.LJ();
                if (listLJ2 == null || !listLJ2.contains("aweme_lifeservice_mall")) {
                    it.remove();
                }
            }
        }
        return listLIZJ;
    }
}
