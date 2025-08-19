package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_transfer_history_conf")
/* loaded from: classes20.dex */
public final class SearchIntermediateContainerSettingsHistory {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final IntermediateSettingsHistory LIZJ;

    static {
        new SearchIntermediateContainerSettingsHistory();
        LIZ = "{\n  \"response_history_type\": 1,\n  \"max_number\": 20,\n  \"exclude_type_list\": [\n    \"hot_search_board\",\n    \"hot_search_board_society\",\n    \"hot_search_board_challenge\",\n    \"hot_search_board_entertainment\",\n    \"hot_search_board_covid19\",\n    \"local_hot_search_board\",\n    \"hot_search\",\n    \"worldcup_board\"\n  ]\n}";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(217));
        LIZIZ = lazy;
        IntermediateSettingsHistory intermediateSettingsHistory = (IntermediateSettingsHistory) SettingsManager.getInstance().getValueSafely("search_transfer_history_conf", IntermediateSettingsHistory.class, null);
        if (intermediateSettingsHistory == null) {
            intermediateSettingsHistory = (IntermediateSettingsHistory) lazy.getValue();
        }
        LIZJ = intermediateSettingsHistory;
    }
}
