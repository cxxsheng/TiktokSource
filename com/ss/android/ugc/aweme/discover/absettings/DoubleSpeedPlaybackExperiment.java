package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_aweme_speed_up_style")
/* loaded from: classes15.dex */
public final class DoubleSpeedPlaybackExperiment {
    public static final DoubleSpeedPlaybackExperiment INSTANCE = new DoubleSpeedPlaybackExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(64));

    public final long autoHideOnUiDelayMillis() {
        if (((Number) LIZ.getValue()).intValue() != 2 && !DoubleSpeedPlaybackExperimentV2.LIZ()) {
            return Long.MIN_VALUE;
        }
        return PageSessionHandleDelay.DEFAULT;
    }

    public final boolean isOpen() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
