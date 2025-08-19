package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("general_search_video_ratio_style")
/* loaded from: classes15.dex */
public final class GeneralSearchVideoRatioStyleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(81));

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ() {
        if ((LIZIZ() == 1 || LIZIZ() == 2 || LIZIZ() == 3) && SearchUiQualityNativeCardExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
