package com.ss.android.ugc.aweme.commerce.sdk.mall.util;

import X.C0N86;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallDeliveryUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(583));

    public static void LIZ(String sessionID) {
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        C0N86 c0n86 = (C0N86) LIZ.getValue();
        if (c0n86 != null) {
            c0n86.LJ(sessionID);
        }
    }
}
