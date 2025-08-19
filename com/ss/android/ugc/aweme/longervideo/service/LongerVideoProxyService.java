package com.ss.android.ugc.aweme.longervideo.service;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongerVideoProxyService {
    public static final LongerVideoProxyService LIZ = new LongerVideoProxyService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(706));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(707));

    @JvmStatic
    public static final ILongerVideoLandscapeService landscapeService() {
        LIZ.getClass();
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ILongerVideoLandscapeService) value;
    }

    @JvmStatic
    public static final ILongerVideoLandscapeMobService mobService() {
        LIZ.getClass();
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ILongerVideoLandscapeMobService) value;
    }
}
