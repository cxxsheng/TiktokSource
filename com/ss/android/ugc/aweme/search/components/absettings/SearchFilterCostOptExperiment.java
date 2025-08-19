package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_filter_cost_opt")
/* loaded from: classes50.dex */
public final class SearchFilterCostOptExperiment {
    public static final Lazy LIZ;

    static {
        FilterCachedPoolOptConfig filterCachedPoolOptConfig = new FilterCachedPoolOptConfig();
        TabFilterCachedPoolOptConfig tabFilterCachedPoolOptConfig = new TabFilterCachedPoolOptConfig();
        tabFilterCachedPoolOptConfig.setEnable(true);
        filterCachedPoolOptConfig.setPoi(tabFilterCachedPoolOptConfig);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(355));
    }

    public static boolean LIZ(String str) {
        FilterCachedPoolOptConfig filterCachedPoolOptConfig;
        TabFilterCachedPoolOptConfig commodity;
        TabFilterCachedPoolOptConfig poi;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(str, "poi")) {
            FilterCachedPoolOptConfig filterCachedPoolOptConfig2 = (FilterCachedPoolOptConfig) LIZ.getValue();
            if (filterCachedPoolOptConfig2 == null || (poi = filterCachedPoolOptConfig2.getPoi()) == null) {
                return false;
            }
            return poi.getEnable();
        }
        if (!Intrinsics.areEqual(str, "commodity") || (filterCachedPoolOptConfig = (FilterCachedPoolOptConfig) LIZ.getValue()) == null || (commodity = filterCachedPoolOptConfig.getCommodity()) == null) {
            return false;
        }
        return commodity.getEnable();
    }
}
