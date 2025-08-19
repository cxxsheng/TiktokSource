package com.ss.android.ugc.aweme.shortvideo.performance.monitor.fps;

import X.C1349390l6s;
import X.InterfaceC2311201FRz;
import com.bytedance.apm.trace.fps.FpsTracer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVFpsMonitor {
    public final C1349390l6s LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        ((FpsTracer) this.LIZJ.getValue()).setIFPSCallBack((DelegateFpsCallback) this.LIZLLL.getValue());
        ((FpsTracer) this.LIZJ.getValue()).setDropFrameCallback((DelegateFpsCallback) this.LIZLLL.getValue());
        ((FpsTracer) this.LIZJ.getValue()).setIBlockTimeCallBack((DelegateFpsCallback) this.LIZLLL.getValue());
        ((FpsTracer) this.LIZJ.getValue()).start();
    }

    public AVFpsMonitor(C1349390l6s scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 266));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 265));
    }

    public final void LIZIZ(InterfaceC2311201FRz interfaceC2311201FRz) {
        if (!this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        ((DelegateFpsCallback) this.LIZLLL.getValue()).LJ = System.currentTimeMillis();
        ((DelegateFpsCallback) this.LIZLLL.getValue()).LJFF = interfaceC2311201FRz;
        ((FpsTracer) this.LIZJ.getValue()).stop();
    }
}
