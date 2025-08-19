package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("life_search_suggest_pass_groupon_params")
/* loaded from: classes20.dex */
public final class SearchPassLifeTrackerParamsExp {
    public static final SearchPassLifeTrackerParamsExp INSTANCE = new SearchPassLifeTrackerParamsExp();
    public static final boolean LIZ;

    public final boolean getEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "life_search_suggest_pass_groupon_params", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
