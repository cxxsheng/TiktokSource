package com.ss.android.ugc.aweme.search.performance.async;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_force_use_double_column_config")
/* loaded from: classes.dex */
public final class SearchGeneralForceUseDoubleColumnConfig {
    public static final SearchGeneralForceUseDoubleColumnConfig INSTANCE = new SearchGeneralForceUseDoubleColumnConfig();
    public static final boolean LIZ;

    public final boolean isEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_force_use_double_column_config", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
