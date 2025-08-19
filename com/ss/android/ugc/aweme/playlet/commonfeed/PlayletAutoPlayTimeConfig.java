package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1697390uAA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_auto_play_time_config")
/* loaded from: classes28.dex */
public final class PlayletAutoPlayTimeConfig {

    @Group(isDefault = true)
    public static final C1697390uAA LIZ = new C1697390uAA();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(709));

    public static C1697390uAA LIZ() {
        C1697390uAA c1697390uAA = (C1697390uAA) LIZIZ.getValue();
        if (c1697390uAA == null) {
            return LIZ;
        }
        return c1697390uAA;
    }
}
