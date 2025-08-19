package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("double_column_bottom_button_ab")
/* loaded from: classes15.dex */
public final class SearchMixMultiSwitchBottomBarExperiment {

    @Group(isDefault = true, value = "线上")
    public static final SearchMixMultiSwitchBottomBarConfig LIZ = new SearchMixMultiSwitchBottomBarConfig(0, 0, 0, 0, 0.5f);
    public static final Lazy LIZIZ;

    public static SearchMixMultiSwitchBottomBarConfig LIZ() {
        return (SearchMixMultiSwitchBottomBarConfig) LIZIZ.getValue();
    }

    static {
        new SearchMixMultiSwitchBottomBarConfig(1, 1, 0, 0, 0.5f);
        new SearchMixMultiSwitchBottomBarConfig(1, 1, 0, 1, 0.5f);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(135));
    }
}
