package com.bytedance.ies.nlemedia;

import X.InterfaceC2395541IjN;
import Y.ARunnableS373S0100000_37;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DefaultNLEExecutor implements InterfaceC2395541IjN {
    public final int LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 33));

    @Override // X.InterfaceC2395541IjN
    public final void shutDown() {
        if (this.LIZIZ) {
            ((ScheduledExecutorService) this.LIZJ.getValue()).shutdown();
        }
    }

    public DefaultNLEExecutor(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC2395541IjN
    public final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (((ScheduledExecutorService) this.LIZJ.getValue()).isShutdown()) {
            return;
        }
        ((ScheduledExecutorService) this.LIZJ.getValue()).execute(new ARunnableS373S0100000_37(runnable, 7));
    }
}
