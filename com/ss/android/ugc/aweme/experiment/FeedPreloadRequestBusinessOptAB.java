package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("feed_preload_request_business_opt")
/* loaded from: classes12.dex */
public final class FeedPreloadRequestBusinessOptAB {
    public static final FeedPreloadRequestBusinessOptAB LIZ = new FeedPreloadRequestBusinessOptAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(225));
    public static boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile Object LJ;

    public static boolean LIZ(int i) {
        if ((((Number) LIZIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
