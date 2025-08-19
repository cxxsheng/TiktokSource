package com.ss.android.ugc.aweme.search.mob;

import X.C1IUN;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* loaded from: classes20.dex */
public class SearchHistoryMobEvent extends BaseSearchMobEvent<SearchHistoryMobEvent> {
    public SearchHistoryMobEvent() {
        super("search_history");
    }

    public final void LJLJL() {
        String strValueOf;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            LJJJLL(searchEnterParamLLIIIILZ.getEnterFromSecond());
            LJJIJIIJI(searchEnterParamLLIIIILZ.getEnterSearchFrom());
            LJJLIIIIJ(searchEnterParamLLIIIILZ.getHomepageMallSearchStyle());
            if (searchEnterParamLLIIIILZ.getHomepageMallSearchButton() == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(searchEnterParamLLIIIILZ.getHomepageMallSearchButton());
            }
            LJJLI(strValueOf);
        }
    }
}
