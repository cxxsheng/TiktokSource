package com.ss.android.ugc.aweme.homepage.dialog_monitor.keva;

import Y.ACallableS407S0100000_20;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DialogMobKevaHelper {
    public static final DialogMobKevaHelper LIZ = new DialogMobKevaHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(436));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZ() {
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (!atomicBoolean.get()) {
                    LIZ.getClass();
                    Lazy lazy = LIZIZ;
                    Map<String, ?> all = ((Keva) lazy.getValue()).getAll();
                    Intrinsics.checkNotNull(all);
                    if (!all.isEmpty()) {
                        ((Keva) lazy.getValue()).clear();
                        Task.callInBackground(new ACallableS407S0100000_20(all, 38));
                    }
                    atomicBoolean.set(true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryMobLastLaunchParams: storeMses: ");
                    sb.append(all);
                    StringBuilderCache.release(sb);
                }
            }
        }
    }
}
