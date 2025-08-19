package com.ss.android.ugc.aweme.discover.model;

import X.C1168140gOX;
import X.C447501hu;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHistoryGetOptSettings;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchHistoryManager {
    public static ISearchHistoryManager LIZIZ() {
        if (CrossDeviceSearchHistoryExperiment.LIZ()) {
            return NormalCrossDeviceSearchHistoryManager.INSTANCE;
        }
        SearchHistoryHelper.INSTANCE.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(SearchHistoryHelper.LIZIZ(), 1).clear();
        NormalSearchHistoryManager normalSearchHistoryManagerLJIIZILJ = NormalSearchHistoryManager.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(normalSearchHistoryManagerLJIIZILJ, "inst(...)");
        return normalSearchHistoryManagerLJIIZILJ;
    }

    public static ISearchHistoryManager LJI(String str) {
        return LIZJ(LIZLLL(str, "", null, null), null);
    }

    public static ISearchHistoryManager LJ(SearchEnterParam searchEnterParam) {
        ISearchHistoryManager iSearchHistoryManagerLIZ = LIZ(searchEnterParam, null);
        if (iSearchHistoryManagerLIZ != null) {
            return iSearchHistoryManagerLIZ;
        }
        return LIZJ(LIZLLL(searchEnterParam.getEnterSearchFrom(), searchEnterParam.getSearchStyle(), null, null), null);
    }

    public static ISearchHistoryManager LJFF(SearchEnterParam searchEnterParam, String str) {
        ISearchHistoryManager iSearchHistoryManagerLIZ = LIZ(searchEnterParam, str);
        if (iSearchHistoryManagerLIZ != null) {
            return iSearchHistoryManagerLIZ;
        }
        return LIZJ(LIZLLL(searchEnterParam.getEnterSearchFrom(), searchEnterParam.getSearchStyle(), str, searchEnterParam), null);
    }

    public static ISearchHistoryManager LIZ(SearchEnterParam searchEnterParam, String str) {
        if (searchEnterParam != null && searchEnterParam.isChallengeHashtag() && C1168140gOX.LIZLLL(searchEnterParam)) {
            return LIZJ(LIZLLL(searchEnterParam.getEnterSearchFrom(), "commodity_center", null, null), null);
        }
        if (searchEnterParam != null && searchEnterParam.isEntity() != 1) {
            if (TextUtils.equals(searchEnterParam.getSearchStyle(), LiveAudienceAvatarConfig.DEFAULT)) {
                if (str != null && !TextUtils.equals(str, "general")) {
                    return LIZJ(LIZLLL(searchEnterParam.getEnterSearchFrom(), searchEnterParam.getSearchStyle(), str, searchEnterParam), null);
                }
                return LIZJ(LIZLLL("", "", null, null), null);
            }
            String historyKey = SearchConfig.getHistoryKey(searchEnterParam);
            if (historyKey != null && C447501hu.LIZ().contains(historyKey)) {
                return LIZJ(8, historyKey);
            }
            if (C1168140gOX.LJII(searchEnterParam)) {
                return LIZJ(9, null);
            }
            if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
                String lifeHistoryKey = searchEnterParam.getLifeHistoryKey();
                if (!TextUtils.isEmpty(lifeHistoryKey)) {
                    return LIZJ(10, lifeHistoryKey);
                }
            }
            return null;
        }
        return LIZJ(LIZLLL("", "", null, null), null);
    }

    public static ISearchHistoryManager LIZJ(int i, String str) {
        switch (i) {
            case 2:
                return PersonalSearchHistoryManager.INSTANCE;
            case 3:
                return NearbySearchHistoryManager.INSTANCE;
            case 4:
                return CommoditySearchHistoryManager.INSTANCE;
            case 5:
                return LifeMallSearchHistoryManager.INSTANCE;
            case 6:
                return ViewedHistorySearchHistoryManager.INSTANCE;
            case 7:
                return ECLiveChannelHistoryManager.INSTANCE;
            case 8:
                SearchCustomKeyHistoryManager.Companion.getClass();
                if (str != null && C447501hu.LIZ().contains(str)) {
                    Map<String, SearchCustomKeyHistoryManager> map = SearchCustomKeyHistoryManager.mManagers;
                    SearchCustomKeyHistoryManager searchCustomKeyHistoryManager = map.get(str);
                    if (searchCustomKeyHistoryManager == null) {
                        searchCustomKeyHistoryManager = new SearchCustomKeyHistoryManager(str);
                    }
                    map.put(str, searchCustomKeyHistoryManager);
                    return searchCustomKeyHistoryManager;
                }
                return LIZIZ();
            case 9:
                return ExperienceSearchHistoryManager.INSTANCE;
            case 10:
                LifeSearchCustomKeyHistoryManager.Companion.getClass();
                if (str == null) {
                    return LifeMallSearchHistoryManager.INSTANCE;
                }
                Map<String, LifeSearchCustomKeyHistoryManager> map2 = LifeSearchCustomKeyHistoryManager.mManagers;
                LifeSearchCustomKeyHistoryManager lifeSearchCustomKeyHistoryManager = map2.get(str);
                if (lifeSearchCustomKeyHistoryManager == null) {
                    lifeSearchCustomKeyHistoryManager = new LifeSearchCustomKeyHistoryManager(str);
                }
                map2.put(str, lifeSearchCustomKeyHistoryManager);
                return lifeSearchCustomKeyHistoryManager;
            case 11:
                return LifeTabSearchHistoryManager.INSTANCE;
            case 12:
                return GoodsTabSearchHistoryManager.INSTANCE;
            default:
                return LIZIZ();
        }
    }

    public static ISearchHistoryManager LJII(String str, String str2, SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null && ((Boolean) SearchHistoryGetOptSettings.LIZ.getValue()).booleanValue()) {
            return LIZJ(LIZLLL(str, str2, null, null), null);
        }
        return LJ(searchEnterParam);
    }

    public static int LIZLLL(String str, String str2, String str3, SearchEnterParam searchEnterParam) {
        if (!Intrinsics.areEqual(str, "others_homepage") && !Intrinsics.areEqual(str, "douyinsearch_homepage_my_tab")) {
            if (TextUtils.equals(str, "personal_homepage") && TextUtils.equals(str2, "history")) {
                return 6;
            }
            if (TextUtils.equals(str, "search_order_center_ecom_live_channel")) {
                return 7;
            }
            if (Intrinsics.areEqual(str, "homepage_fresh")) {
                return 3;
            }
            if (C1168140gOX.LJ(str, str2)) {
                return 4;
            }
            if (C1168140gOX.LJIILL(str, str2)) {
                return 5;
            }
            if (TextUtils.equals(str2, "commodity_center")) {
                return 4;
            }
            if (!SearchMiddleSupportMultiTabsExp.LIZ() || !C1168140gOX.LJIIJJI(searchEnterParam) || str3 == null || TextUtils.equals(str3, "general")) {
                return 1;
            }
            if (TextUtils.equals(str3, "goods")) {
                return 12;
            }
            if (!TextUtils.equals(str3, "poi")) {
                return 1;
            }
            return 11;
        }
        return 2;
    }
}
