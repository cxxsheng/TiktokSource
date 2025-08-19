package com.bytedance.ies.security.settings;

import X.C1237270iC2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("sec_gateway_abtest")
/* loaded from: classes21.dex */
public final class GatewayABConfig {
    public static final C1237270iC2 LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        C1237270iC2 c1237270iC2 = new C1237270iC2(false, null, null, null, false);
        C1237270iC2 c1237270iC22 = (C1237270iC2) ABManager.getInstance().getValueSafely(true, "sec_gateway_abtest", 31744, C1237270iC2.class, c1237270iC2);
        if (c1237270iC22 != null) {
            c1237270iC2 = c1237270iC22;
        }
        LIZ = c1237270iC2;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(50));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(51));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(49));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(52));
    }
}
