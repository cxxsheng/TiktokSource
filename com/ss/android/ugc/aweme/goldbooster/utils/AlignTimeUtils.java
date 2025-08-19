package com.ss.android.ugc.aweme.goldbooster.utils;

import com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class AlignTimeUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(315));

    public static long LIZ() {
        ((IServerTimeService) LIZ.getValue()).getServerTime();
        return System.currentTimeMillis() / 1000;
    }
}
