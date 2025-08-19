package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_video_abstract_auto_open_panel")
/* loaded from: classes15.dex */
public final class VideoAbstractAutoOpenPanelExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(442));

    public static boolean LIZ(boolean z) {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || (((Number) lazy.getValue()).intValue() == 0 && z)) {
            return true;
        }
        return false;
    }
}
