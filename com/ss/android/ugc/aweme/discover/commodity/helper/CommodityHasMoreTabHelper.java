package com.ss.android.ugc.aweme.discover.commodity.helper;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.SearchABTabSwitchConfig;
import com.ss.android.ugc.aweme.settings.SearchABTabSwitchSettings;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommodityHasMoreTabHelper {
    static {
        new CommodityHasMoreTabHelper();
    }

    @JvmStatic
    public static final boolean saasHasMoreTabs(SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null) {
            return false;
        }
        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        String str = "";
        if (enterSearchFrom == null) {
            enterSearchFrom = "";
        }
        String enterFromSecond = searchEnterParam.getEnterFromSecond();
        if (enterFromSecond != null) {
            str = enterFromSecond;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(enterSearchFrom);
        sb.append('_');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
        List<String> ecSearchHasTabOpen = SearchTabIndexRollbackSwitchSettings.LIZ().getEcSearchHasTabOpen();
        if (ecSearchHasTabOpen == null) {
            ecSearchHasTabOpen = new ArrayList<>();
        }
        if (ecSearchHasTabOpen.contains(strRelease)) {
            return false;
        }
        return LIZ(searchEnterParam, true);
    }

    @JvmStatic
    public static final boolean LIZ(SearchEnterParam searchEnterParam, boolean z) {
        List<String> ecSearchHasTabOpen;
        if (searchEnterParam == null) {
            return false;
        }
        Integer shouldKeepOneCommodityTab = searchEnterParam.getShouldKeepOneCommodityTab();
        if (shouldKeepOneCommodityTab != null && shouldKeepOneCommodityTab.intValue() == 0) {
            return true;
        }
        if (!Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "search_order_center") && !Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "hot_search_ecom_full_board")) {
            return false;
        }
        String enterFromSecond = searchEnterParam.getEnterFromSecond();
        if (enterFromSecond != null) {
            Lazy lazy = SearchABTabSwitchSettings.LIZIZ;
            if (!((SearchABTabSwitchConfig) lazy.getValue()).getEnable()) {
                ecSearchHasTabOpen = new ArrayList<>();
            } else {
                ecSearchHasTabOpen = ((SearchABTabSwitchConfig) lazy.getValue()).getEcSearchHasTabOpen();
                if (ecSearchHasTabOpen == null) {
                    ecSearchHasTabOpen = CollectionsKt__CollectionsKt.mutableListOf("xtab_homepage__homepage_top_tab.video_search_product_card__mallpage_search");
                }
            }
            if (ecSearchHasTabOpen.contains(enterFromSecond) && !z) {
                return true;
            }
        }
        Integer shouldKeepOneCommodityTab2 = searchEnterParam.getShouldKeepOneCommodityTab();
        if (shouldKeepOneCommodityTab2 != null && shouldKeepOneCommodityTab2.intValue() == 1) {
            return false;
        }
        return true;
    }
}
