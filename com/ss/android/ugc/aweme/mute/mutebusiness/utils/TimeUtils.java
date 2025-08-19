package com.ss.android.ugc.aweme.mute.mutebusiness.utils;

import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TimeUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(419));

    public static boolean LIZIZ(long j, long j2, long j3) {
        long j4 = 60;
        return j3 - j2 > (((j * ((long) 24)) * j4) * j4) * ((long) 1000);
    }

    public static long LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((ITeenModeService) value).getServerTime();
    }
}
