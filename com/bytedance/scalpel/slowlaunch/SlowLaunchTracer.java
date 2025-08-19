package com.bytedance.scalpel.slowlaunch;

import X.C1272980j7d;
import X.C1273010j7g;
import X.C1273020j7h;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.ScalpelSlowLaunchConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SlowLaunchTracer extends C1273020j7h {
    public static volatile boolean LIZJ;
    public static C1273020j7h LIZLLL;
    public static final SlowLaunchTracer LIZIZ = new SlowLaunchTracer();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(261));

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void report() {
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.report();
        }
    }

    @Override // X.InterfaceC1273130j7s
    public final void LIZ() {
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LIZ();
        }
        C1273010j7g.LIZ.LIZ();
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZIZ() {
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LIZIZ();
        }
        C1273010j7g.LIZ.LIZIZ();
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZLLL() {
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LIZLLL();
        }
        C1273010j7g.LIZ.LIZLLL();
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LJI() {
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LJI();
        }
        C1273010j7g.LIZ.LJFF();
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LIZJ(name);
        }
        C1273010j7g.LIZ.LIZJ(name);
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1273020j7h c1273020j7h = LIZLLL;
        if (c1273020j7h != null) {
            c1273020j7h.LJ(name);
        }
        C1273010j7g.LIZ.LJ(name);
    }

    @Override // X.InterfaceC1273130j7s
    public final void LJFF(ScalpelSlowLaunchConfig slowLaunchConfig) {
        C1273020j7h weightSlowLaunch;
        Intrinsics.checkNotNullParameter(slowLaunchConfig, "slowLaunchConfig");
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        if (slowLaunchConfig.LIZLLL()) {
            weightSlowLaunch = new LightSlowLaunch();
        } else {
            weightSlowLaunch = new WeightSlowLaunch();
        }
        LIZLLL = weightSlowLaunch;
        weightSlowLaunch.LJFF(slowLaunchConfig);
        C1272980j7d.LIZ().LIZIZ |= 32;
    }
}
