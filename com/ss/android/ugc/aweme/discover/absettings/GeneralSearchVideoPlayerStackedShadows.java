package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_video_player_component_stacked_shadows_disable")
/* loaded from: classes15.dex */
public final class GeneralSearchVideoPlayerStackedShadows {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(73));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
