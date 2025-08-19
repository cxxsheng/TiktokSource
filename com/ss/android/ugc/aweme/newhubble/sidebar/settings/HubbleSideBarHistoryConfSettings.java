package com.ss.android.ugc.aweme.newhubble.sidebar.settings;

import X.C1167200gN1;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("hubble_side_bar_history_conf")
/* loaded from: classes20.dex */
public final class HubbleSideBarHistoryConfSettings {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final C1167200gN1 LIZJ;

    static {
        new HubbleSideBarHistoryConfSettings();
        LIZ = "{\n  \"response_history_type\": 1,\n  \"max_number\": 30,\n  \"exclude_type_list\": [\n    \"hot_search_board\",\n    \"hot_search_board_society\",\n    \"hot_search_board_challenge\",\n    \"hot_search_board_entertainment\",\n    \"hot_search_board_covid19\",\n    \"local_hot_search_board\",\n    \"hot_search\",\n    \"worldcup_board\",\n    \"qa_search_board\",\n    \"search_middle_page_recom_watch\",\n    \"hot_search_board_seeding\"\n  ]\n}";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(442));
        LIZIZ = lazy;
        C1167200gN1 c1167200gN1 = (C1167200gN1) SettingsManager.getInstance().getValueSafely("hubble_side_bar_history_conf", C1167200gN1.class, null);
        if (c1167200gN1 == null) {
            c1167200gN1 = (C1167200gN1) lazy.getValue();
        }
        LIZJ = c1167200gN1;
    }
}
