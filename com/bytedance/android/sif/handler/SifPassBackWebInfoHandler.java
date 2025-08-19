package com.bytedance.android.sif.handler;

import X.C1545420qD3;
import X.C1548490qI0;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifPassBackWebInfoHandler {
    public static final SifPassBackWebInfoHandler LIZ = new SifPassBackWebInfoHandler();
    public static final String LIZIZ = SifPassBackWebInfoHandler.class.getSimpleName();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(90));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(89));

    static {
        new AtomicInteger(0);
    }

    public static boolean LIZ(C1548490qI0 c1548490qI0, C1545420qD3 c1545420qD3) {
        if ((c1548490qI0 instanceof C1548490qI0) && (c1545420qD3 instanceof C1545420qD3)) {
            BooleanParam booleanParam = c1545420qD3.LJJIJIL;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enableWebReport");
                booleanParam = null;
            }
            if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
