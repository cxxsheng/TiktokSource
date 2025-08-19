package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("general_search_video_player_native")
/* loaded from: classes15.dex */
public final class GeneralSearchVideoPlayerNative {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(71));

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!LIZ() && !SoDesignVideoPlayerExp.LIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
