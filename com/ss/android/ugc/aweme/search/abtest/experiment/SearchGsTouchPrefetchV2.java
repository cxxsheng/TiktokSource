package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_gs_touch_prefetch_v2")
/* loaded from: classes15.dex */
public final class SearchGsTouchPrefetchV2 {
    public static final SearchGsTouchPrefetchV2 INSTANCE = new SearchGsTouchPrefetchV2();
    public static final boolean LIZ;

    public final boolean getEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_gs_touch_prefetch_v2", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
