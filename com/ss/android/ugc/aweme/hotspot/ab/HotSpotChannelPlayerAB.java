package com.ss.android.ugc.aweme.hotspot.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("hot_spot_channel_player_opt")
/* loaded from: classes36.dex */
public final class HotSpotChannelPlayerAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(539));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2 = false;
        if (LIZ() != 1 && LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        if (LIZ() == 2 || LIZ() == 3) {
            z2 = true;
        }
        LIZJ = z2;
    }
}
