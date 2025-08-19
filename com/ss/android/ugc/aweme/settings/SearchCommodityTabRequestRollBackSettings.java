package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("search_commodity_tab_request_rollback")
/* loaded from: classes13.dex */
public final class SearchCommodityTabRequestRollBackSettings {
    public static final SearchCommodityTabRequestRollBackSettings INSTANCE = new SearchCommodityTabRequestRollBackSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final SearchCommodityTabRequestRollBackConfig LIZ = new SearchCommodityTabRequestRollBackConfig(true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(937));

    public final boolean getChangeConfig() {
        return ((SearchCommodityTabRequestRollBackConfig) LIZIZ.getValue()).getChangeOpen();
    }

    public final boolean getSaasChangeConfig() {
        return ((SearchCommodityTabRequestRollBackConfig) LIZIZ.getValue()).getSaasChangeOpen();
    }
}
