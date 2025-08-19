package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_tab_index_rollback_switch")
/* loaded from: classes20.dex */
public final class SearchTabIndexRollbackSwitchSettings {
    public static final SearchTabIndexRollbackSwitchSettings LIZ = new SearchTabIndexRollbackSwitchSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final SearchTabIndexRollbackSwitchConfig LIZIZ = new SearchTabIndexRollbackSwitchConfig(true, true, true, true, true, true, true, true, new ArrayList(), true, new ArrayList(), true, true, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(997));

    public static SearchTabIndexRollbackSwitchConfig LIZ() {
        return (SearchTabIndexRollbackSwitchConfig) LIZJ.getValue();
    }

    public static boolean LIZJ() {
        return LIZ().getOpenPreloadOnGoodsTab();
    }

    @JvmStatic
    public static final boolean isEcSearchHistoricalWordOneClick() {
        LIZ.getClass();
        return LIZ().getEcSearchHistoricalWordOneClick();
    }

    @JvmStatic
    public static final boolean isRepairTabCreationSwitchOpen() {
        LIZ.getClass();
        return LIZ().getRepairTabCreationSwitch();
    }

    @JvmStatic
    public static final boolean LIZIZ(ECSearchParam eCSearchParam) {
        int pageType;
        SearchEnterParam searchEnterParam;
        if (eCSearchParam != null) {
            pageType = eCSearchParam.getPageType();
        } else {
            pageType = 1;
        }
        LIZ.getClass();
        boolean ecSearchTabCanScroll = LIZ().getEcSearchTabCanScroll();
        List<Integer> ecSearchTabCanScrollFromPageType = LIZ().getEcSearchTabCanScrollFromPageType();
        if (ecSearchTabCanScrollFromPageType == null) {
            ecSearchTabCanScrollFromPageType = new ArrayList<>();
        }
        if (eCSearchParam != null) {
            searchEnterParam = eCSearchParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (!CommodityHasMoreTabHelper.saasHasMoreTabs(searchEnterParam) || !ecSearchTabCanScroll) {
            return false;
        }
        return !ecSearchTabCanScrollFromPageType.contains(Integer.valueOf(pageType));
    }
}
