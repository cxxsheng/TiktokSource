package com.bytedance.libcore.blade.memory;

import com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class BlockGcTracer {
    public static volatile boolean LIZIZ;
    public static final BlockGcTracer LIZ = new BlockGcTracer();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(131));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(130));

    public final void LIZ() {
        synchronized (this) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            ((ScalpelMemoryPerfCollector) LIZJ.getValue()).start();
        }
    }
}
