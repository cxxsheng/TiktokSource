package com.ss.android.ugc.aweme.longvideoplus.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("long_video_episode_highlights")
/* loaded from: classes13.dex */
public final class LongVideoHighlightsExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(763));

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ() {
        if (LIZJ() != 3 && LIZJ() != 4) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (LIZJ() == 1 || LIZJ() == 2 || LIZJ() == 4) {
            return true;
        }
        return false;
    }
}
