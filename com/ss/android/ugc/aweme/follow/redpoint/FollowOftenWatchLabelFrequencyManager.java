package com.ss.android.ugc.aweme.follow.redpoint;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class FollowOftenWatchLabelFrequencyManager {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(126));
        LIZ = lazy;
        ((Keva) lazy.getValue()).getLong("often_watch_exit_start_time", 0L);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(125));
    }
}
