package com.ss.android.ugc.aweme.search.performance.async;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_double_column_card_pre_create")
/* loaded from: classes.dex */
public final class SearchGeneralDoubleColumnCardPreCreate {
    public static final SearchGeneralDoubleColumnCardPreCreate INSTANCE = new SearchGeneralDoubleColumnCardPreCreate();
    public static final boolean LIZ;

    public final boolean isEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_double_column_card_pre_create", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
