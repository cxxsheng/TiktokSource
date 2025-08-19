package com.ss.android.ugc.aweme.feed.util;

import X.C412200FzD;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.follow.api.FollowFeedIndicatorApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS46S0010000_40;

/* loaded from: classes36.dex */
public final class FollowFeedIndicatorReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(158));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(157));
    public static long LIZJ = -1;
    public static boolean LIZLLL;

    public static void LIZ(int i) {
        FollowFeedIndicatorApi.LIZ.getClass();
        RxExtKt.LIZ(C412200FzD.LIZ().reportReachEnd(i)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS46S0010000_40(false, 2), 49), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(344), 49));
    }
}
