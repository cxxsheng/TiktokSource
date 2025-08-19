package com.bytedance.ies.nlemedia;

import X.InterfaceC2395541IjN;
import Y.ARunnableS373S0100000_37;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SingleTaskFIFOExecutor implements InterfaceC2395541IjN {
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 78));

    @Override // X.InterfaceC2395541IjN
    public final void shutDown() {
        if (this.LIZ) {
            ((ThreadPoolExecutor) this.LIZIZ.getValue()).shutdown();
        }
    }

    @Override // X.InterfaceC2395541IjN
    public final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (((ThreadPoolExecutor) this.LIZIZ.getValue()).isShutdown()) {
            return;
        }
        ((ThreadPoolExecutor) this.LIZIZ.getValue()).execute(new ARunnableS373S0100000_37(runnable, 9));
    }
}
