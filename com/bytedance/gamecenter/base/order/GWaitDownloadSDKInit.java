package com.bytedance.gamecenter.base.order;

import X.C11NJ;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GWaitDownloadSDKInit {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(221));
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ(C11NJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AtomicBoolean atomicBoolean = LIZIZ;
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                listener.LIZ(true);
                return;
            }
            Lazy lazy = LIZ;
            if (!((CopyOnWriteArrayList) lazy.getValue()).contains(listener)) {
                ((CopyOnWriteArrayList) lazy.getValue()).add(listener);
            }
        }
    }

    public static void LIZIZ(C11NJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (LIZIZ) {
            Lazy lazy = LIZ;
            if (((CopyOnWriteArrayList) lazy.getValue()).contains(listener)) {
                ((CopyOnWriteArrayList) lazy.getValue()).remove(listener);
            }
        }
    }
}
