package com.bytedance.android.xr.business.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("xr_background_push_opt")
/* loaded from: classes31.dex */
public final class XrBackgroundPushOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(37));

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 2) == 2) {
            return true;
        }
        return false;
    }
}
