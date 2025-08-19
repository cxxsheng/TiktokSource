package com.bytedance.android.xr.business.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("xrtc_clear_inner_push")
/* loaded from: classes31.dex */
public final class XrClearInnerPush {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(38));
        LIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(39));
        LIZIZ = lazy2;
        if (!((Boolean) lazy.getValue()).booleanValue() && !((Boolean) lazy2.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        LIZJ = z;
    }
}
