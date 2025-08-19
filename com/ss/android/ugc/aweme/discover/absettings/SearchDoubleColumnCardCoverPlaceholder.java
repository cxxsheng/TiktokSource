package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_waterfall_placeholder_update_enable")
/* loaded from: classes15.dex */
public final class SearchDoubleColumnCardCoverPlaceholder {
    public static final SearchDoubleColumnCardCoverPlaceholder INSTANCE = new SearchDoubleColumnCardCoverPlaceholder();
    public static final boolean LIZ;

    public final boolean isEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_waterfall_placeholder_update_enable", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
