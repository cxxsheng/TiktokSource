package com.bytedance.bdp.appbase.service.protocol.launch;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class RestartABHelper {
    public static final RestartABHelper INSTANCE = new RestartABHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(208));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(209));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(207));

    public final boolean getFeedPlayRestartEnable() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
