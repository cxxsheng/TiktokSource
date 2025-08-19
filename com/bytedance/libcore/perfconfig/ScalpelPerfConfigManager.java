package com.bytedance.libcore.perfconfig;

import X.InterfaceC1274010j9I;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelPerfConfigManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(198));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(199));

    public static void LIZ(InterfaceC1274010j9I listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = LIZIZ;
        if (((CopyOnWriteArrayList) lazy.getValue()).contains(listener)) {
            return;
        }
        ((CopyOnWriteArrayList) lazy.getValue()).add(listener);
        Lazy lazy2 = LIZ;
        if (!((ConcurrentHashMap) lazy2.getValue()).isEmpty()) {
            listener.LIZ((ConcurrentHashMap) lazy2.getValue());
        }
    }
}
