package com.bytedance.android.xr.utils;

import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrHostInquireUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(178));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(179));

    public static IXrtcHostInquireService LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IXrtcHostInquireService) value;
    }

    public static String LIZIZ() {
        return LIZ().getInnerPushEnterFrom();
    }

    public static boolean LIZJ() {
        return LIZ().isTeenModeON();
    }
}
