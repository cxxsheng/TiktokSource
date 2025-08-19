package com.ss.android.ugc.aweme.ml.video.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("long_video_episode_panel_style")
/* loaded from: classes14.dex */
public final class LongVideoPanelExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(492));

    public static boolean LIZ() {
        if (LIZIZ() == 1 || LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
