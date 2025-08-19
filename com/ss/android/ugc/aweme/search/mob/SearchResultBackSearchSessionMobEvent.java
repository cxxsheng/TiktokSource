package com.ss.android.ugc.aweme.search.mob;

import X.C1165780gKj;
import X.C1178580gfN;
import X.C1181120gjT;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* loaded from: classes15.dex */
public final class SearchResultBackSearchSessionMobEvent extends BaseSearchMobEvent<SearchResultBackSearchSessionMobEvent> {
    public static long LJJII;
    public static long LJJIII;
    public static SearchResultParam LJJIIJZLJL;
    public static int LJJIIZ;
    public static final SearchResultBackSearchSessionMobEvent LJJIFFI = new SearchResultBackSearchSessionMobEvent();
    public static final String LJJIIJ = "duration";

    public SearchResultBackSearchSessionMobEvent() {
        super("back_search_session");
    }

    public final void LJLJL(SearchResultParam searchResultParam, Integer num) {
        int index;
        String enterSearchFrom;
        String str;
        SearchCommonMobParam searchCommonMobParamLJII;
        if (searchResultParam == null) {
            C1181120gjT.LIZLLL("SearchResultBackSearchSessionMobEvent", "mSearchParam == null");
            return;
        }
        if (num != null) {
            index = num.intValue();
        } else {
            index = searchResultParam.getIndex();
        }
        LJJJLZIJ(searchResultParam.getSearchFrom());
        SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
        String groupId = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        LJJIJIIJI(enterSearchFrom);
        LJLIIIL(C1165780gKj.LJ(index));
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(index)) == null || (str = searchCommonMobParamLJII.LIZ) == null) {
            str = "";
        }
        LJJLL(str);
        LJJZ(searchResultParam.getKeyword());
        Integer numValueOf = Integer.valueOf((int) (LJJIII - LJJII));
        String str2 = LJJIIJ;
        LJJI(str2, String.valueOf(numValueOf));
        SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
        if (searchEnterParam2 != null) {
            groupId = searchEnterParam2.getGroupId();
        }
        LJJIJIL(groupId);
        LJJI(str2, String.valueOf(Integer.valueOf((int) (LJJIII - LJJII))));
    }
}
