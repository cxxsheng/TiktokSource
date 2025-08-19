package com.ss.android.ugc.aweme.discover.commodity.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_transfer_commodity_history_conf")
/* loaded from: classes20.dex */
public final class CommodityIntermediateContainerSettingsHistory {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final IntermediateSettingsHistory LIZJ;

    static {
        new CommodityIntermediateContainerSettingsHistory();
        LIZ = "{\n    \"response_history_type\": 1,\n    \"max_number\": 10,\n    \"search_style\": \"commodity_center\",\n    \"exclude_type_list\": [],\n    \"entry_show_tag\": [\n        \"search_order_center\",\n        \"search_product_detail\"\n    ]\n}";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(161));
        LIZIZ = lazy;
        IntermediateSettingsHistory intermediateSettingsHistory = (IntermediateSettingsHistory) SettingsManager.getInstance().getValueSafely("search_transfer_commodity_history_conf", IntermediateSettingsHistory.class, null);
        if (intermediateSettingsHistory == null) {
            intermediateSettingsHistory = (IntermediateSettingsHistory) lazy.getValue();
        }
        LIZJ = intermediateSettingsHistory;
    }
}
