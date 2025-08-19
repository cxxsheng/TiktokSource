package com.bytedance.bdauditsdkbase;

import X.C832570Wea;
import X.C832580Web;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class TMProcessKillerConfigCache {
    public final C832570Wea LIZ;
    public static final C832580Web LIZJ = new C832580Web();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(23));

    public final boolean LIZ() {
        C832570Wea c832570Wea = this.LIZ;
        if (c832570Wea != null) {
            return c832570Wea.LIZIZ;
        }
        LIZJ.getClass();
        return C832580Web.LIZ().getBoolean("monitor_enable", false);
    }

    public TMProcessKillerConfigCache(C832570Wea c832570Wea) {
        this.LIZ = c832570Wea;
    }
}
