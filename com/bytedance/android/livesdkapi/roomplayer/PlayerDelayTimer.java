package com.bytedance.android.livesdkapi.roomplayer;

import X.HandlerC903730ZQq;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerDelayTimer {
    public final long LIZ;
    public final Runnable LIZIZ;
    public volatile int LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;

    public final synchronized void LIZ() {
        QmiHandler.removeMessages2((HandlerC903730ZQq) this.LJ.getValue(), this.LIZLLL);
        this.LIZJ = 1;
    }

    public PlayerDelayTimer(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = j;
        this.LIZIZ = runnable;
        this.LIZJ = 4;
        this.LIZLLL = 1;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 452));
    }
}
