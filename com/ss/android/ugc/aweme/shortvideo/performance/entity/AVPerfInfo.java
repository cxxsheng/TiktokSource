package com.ss.android.ugc.aweme.shortvideo.performance.entity;

import X.C1349390l6s;
import X.C2311191FRy;
import X.C437200GyR;
import X.C459720Htf;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVPerfInfo {
    public double LIZJ;
    public boolean LJ;
    public long LJI;
    public C1349390l6s LIZ = new C1349390l6s((String) null, (String) null, (Function1) null, 15);
    public C437200GyR LIZIZ = new C437200GyR();
    public C2311191FRy LIZLLL = new C2311191FRy();
    public C459720Htf LJFF = new C459720Htf(0);

    public final double LIZ() {
        long j = this.LIZLLL.LIZJ;
        if (j <= 0) {
            return -1.0d;
        }
        return r3.LIZIZ / j;
    }

    public final void LIZIZ(AVPerfBaseMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LJI = System.currentTimeMillis();
        Lazy lazy = AVPerfMonitorUtils.LIZ;
        ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, monitor, 50);
        Lazy lazy2 = AVPerfMonitorUtils.LIZIZ;
        if (((AVPerfMonitorSwitch) lazy2.getValue()).getEnableCPUPerf()) {
            aLambdaS575S0200000_50.invoke();
        }
        AVPerfMonitorUtils.LJ(new ALambdaS575S0200000_50(this, monitor, 51));
        ALambdaS575S0200000_50 aLambdaS575S0200000_502 = new ALambdaS575S0200000_50(this, monitor, 52);
        if (((AVPerfMonitorSwitch) lazy2.getValue()).getEnableMEMPerf()) {
            aLambdaS575S0200000_502.invoke();
        }
        ALambdaS575S0200000_50 aLambdaS575S0200000_503 = new ALambdaS575S0200000_50(this, monitor, 53);
        if (((AVPerfMonitorSwitch) lazy2.getValue()).getEnablePowerPerf()) {
            aLambdaS575S0200000_503.invoke();
        }
    }
}
