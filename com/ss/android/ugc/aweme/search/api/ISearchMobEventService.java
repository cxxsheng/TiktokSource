package com.ss.android.ugc.aweme.search.api;

import X.AbstractC20793016Ib;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes20.dex */
public interface ISearchMobEventService {
    void mobClickTickerIconEntrance(Aweme aweme, String str, String str2, Fragment fragment);

    void mobGeneralEvent(String str, AbstractC20793016Ib<?> abstractC20793016Ib, Map<String, ? extends Object> map);

    void mobShowTickerIconEntrance(Aweme aweme, String str, Fragment fragment);

    void mobTrendingShow(int i, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, Fragment fragment);

    void mobTrendingShowMasked(int i, String str, String str2, String str3, Map<String, String> map, Fragment fragment);

    void mobTrendingWordsClick(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Map<String, String> map, String str9, String str10, String str11, Fragment fragment);

    void mobTrendingWordsShow(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Map<String, String> map, String str9, String str10, String str11, Fragment fragment);

    void mobTrendingWordsShowMasked(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Fragment fragment);

    void onSearchEntranceShow(String str, Aweme aweme, Map<String, String> map);

    void searchEtPasteText(String str, String str2, String str3, String str4);
}
