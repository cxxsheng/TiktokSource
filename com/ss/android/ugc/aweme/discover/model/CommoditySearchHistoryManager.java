package com.ss.android.ugc.aweme.discover.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommoditySearchHistoryManager extends NormalSearchHistoryManager {
    public static final CommoditySearchHistoryManager INSTANCE = new CommoditySearchHistoryManager();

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

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return "commodity_history";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final void LJIJJ(SearchHistory searchHistory) {
        if (searchHistory.LJIIJJI() == null || Intrinsics.areEqual(searchHistory.LJIIJJI(), "")) {
            searchHistory.LJJI("center_history");
        }
    }
}
