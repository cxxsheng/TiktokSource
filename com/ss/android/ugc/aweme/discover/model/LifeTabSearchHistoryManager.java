package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.discover.absettings.SearchHistoryCompleteIsolationExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifeTabSearchHistoryManager extends NormalSearchHistoryManager {
    public static final LifeTabSearchHistoryManager INSTANCE = new LifeTabSearchHistoryManager();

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
        return "recent_history_life_tab";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final void LJIILLIIL() {
        super.LJIILLIIL();
        if (SearchHistoryCompleteIsolationExp.LIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<SearchHistory> listLIZJ = LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((SearchHistory) it.next()).LIZLLL();
            if (strLIZLLL != null) {
                arrayList.add(strLIZLLL);
            }
        }
        for (int size = ((ArrayList) LifeMallSearchHistoryManager.INSTANCE.LIZJ()).size() - 1; -1 < size; size--) {
            SearchHistory searchHistory = (SearchHistory) ((ArrayList) LifeMallSearchHistoryManager.INSTANCE.LIZJ()).get(size);
            if (!CollectionsKt___CollectionsKt.contains(arrayList, searchHistory.LIZLLL())) {
                SearchHistory searchHistory2 = new SearchHistory(searchHistory.LIZLLL(), 0);
                String strLJII = searchHistory.LJII();
                if (strLJII == null) {
                    strLJII = "normal_search";
                }
                searchHistory2.LJIJJLI(strLJII);
                String strLJIIL = searchHistory.LJIIL();
                if (strLJIIL == null) {
                    strLJIIL = "";
                }
                searchHistory2.LJJIFFI(strLJIIL);
                LJI(searchHistory2);
            }
        }
    }
}
