package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_transfer_life_history_conf")
/* loaded from: classes20.dex */
public final class PoiLifeMallIntermediateContainerSettingsHistory {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final IntermediateSettingsHistory LIZJ;

    static {
        new PoiLifeMallIntermediateContainerSettingsHistory();
        LIZ = "{\n    \"response_history_type\": 1,\n    \"max_number\": 10,\n    \"exclude_typesearch_transfer_scan_guide_list\": [\"hot_search_board\"]\n}";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(215));
        LIZIZ = lazy;
        IntermediateSettingsHistory intermediateSettingsHistory = (IntermediateSettingsHistory) SettingsManager.getInstance().getValueSafely("search_transfer_life_history_conf", IntermediateSettingsHistory.class, null);
        if (intermediateSettingsHistory == null) {
            intermediateSettingsHistory = (IntermediateSettingsHistory) lazy.getValue();
        }
        LIZJ = intermediateSettingsHistory;
    }
}
