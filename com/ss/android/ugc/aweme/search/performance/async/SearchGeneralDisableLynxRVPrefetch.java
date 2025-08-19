package com.ss.android.ugc.aweme.search.performance.async;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_disable_lynx_rv_prefetch")
/* loaded from: classes15.dex */
public final class SearchGeneralDisableLynxRVPrefetch {
    public static final SearchGeneralDisableLynxRVPrefetch INSTANCE = new SearchGeneralDisableLynxRVPrefetch();
    public static final boolean LIZ;

    public final boolean isRVPrefetchDisable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_disable_lynx_rv_prefetch", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
