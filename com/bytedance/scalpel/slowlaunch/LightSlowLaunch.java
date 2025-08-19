package com.bytedance.scalpel.slowlaunch;

import X.C0ITO;
import X.C1273020j7h;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.ScalpelSlowLaunchConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LightSlowLaunch extends C1273020j7h {
    public int LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(95));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 43));

    @Override // X.InterfaceC1273130j7s
    public final void LIZ() {
        QmiHandler.removeCallbacks2(C0ITO.LIZ.LIZ(), (Runnable) this.LJ.getValue());
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1273130j7s
    public final void LJFF(ScalpelSlowLaunchConfig slowLaunchConfig) {
        Intrinsics.checkNotNullParameter(slowLaunchConfig, "slowLaunchConfig");
        this.LIZ = slowLaunchConfig;
        C0ITO.LIZ.LIZ().postDelayed((Runnable) this.LJ.getValue(), slowLaunchConfig.LJ() + slowLaunchConfig.LIZIZ());
    }
}
