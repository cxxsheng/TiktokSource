package com.ss.android.ugc.aweme.following.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("following_live_draw_list_experiment")
/* loaded from: classes33.dex */
public final class FollowingLiveDrawExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(317));
        LIZ = lazy;
        LIZIZ = ((Boolean) lazy.getValue()).booleanValue();
    }
}
