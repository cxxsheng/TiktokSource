package com.ss.android.ugc.aweme.playlet.commonfeed;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_auto_play_ignore_popview")
/* loaded from: classes28.dex */
public final class PlayletAutoPlayIgnorePopView {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(706));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
