package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_mix_slide_perf_opt")
/* loaded from: classes15.dex */
public final class SearchMixSlidePerfOpt {
    public static final boolean isEnable;
    public static final boolean mobEnable;
    public static final boolean xmlEnable;

    static {
        boolean z;
        boolean z2;
        new SearchMixSlidePerfOpt();
        boolean z3 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_mix_slide_perf_opt", 31744, 0);
        if ((intValue & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        isEnable = z;
        if ((intValue & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        mobEnable = z2;
        if ((intValue & 4) != 4) {
            z3 = false;
        }
        xmlEnable = z3;
    }
}
