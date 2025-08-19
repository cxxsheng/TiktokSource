package com.tt.miniapphost.ad.flow.util;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class FlowAdSettingsHelper {
    public static final FlowAdSettingsHelper INSTANCE = new FlowAdSettingsHelper();
    public static final String AD_SETTINGS_KEY = "bdp_ad_enable_config";
    public static final String AB_KEY = "bdp_flow_ad_config";
    public static final String FLOW_AD_OPTIMIZE_AD_KEY = "bdp_flow_ad_optimize";
    public static final String FLOW_AD_KEY = "flow_ad";
    public static final String FLOW_AD_TIMEOUT_KEY = "timeout";
    public static final String OPEN_KEY = "open";
    public static final String ENABLE_PLAY_WHEN_DISPLAY_KEY = "enable_play_when_display";
    public static final Lazy flowAdMaxForceStayMills$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(156));
    public static final Lazy open$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(157));
    public static final Lazy enablePlayWhenDisplay$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(155));

    public final String getAB_KEY() {
        return AB_KEY;
    }

    public final String getAD_SETTINGS_KEY() {
        return AD_SETTINGS_KEY;
    }

    public final String getENABLE_PLAY_WHEN_DISPLAY_KEY() {
        return ENABLE_PLAY_WHEN_DISPLAY_KEY;
    }

    public final String getFLOW_AD_KEY() {
        return FLOW_AD_KEY;
    }

    public final String getFLOW_AD_OPTIMIZE_AD_KEY() {
        return FLOW_AD_OPTIMIZE_AD_KEY;
    }

    public final String getFLOW_AD_TIMEOUT_KEY() {
        return FLOW_AD_TIMEOUT_KEY;
    }

    public final String getOPEN_KEY() {
        return OPEN_KEY;
    }

    public final boolean getEnablePlayWhenDisplay() {
        return ((Boolean) enablePlayWhenDisplay$delegate.getValue()).booleanValue();
    }

    public final long getFlowAdMaxForceStayMills() {
        return ((Number) flowAdMaxForceStayMills$delegate.getValue()).longValue();
    }

    public final boolean getOpen() {
        return ((Boolean) open$delegate.getValue()).booleanValue();
    }
}
