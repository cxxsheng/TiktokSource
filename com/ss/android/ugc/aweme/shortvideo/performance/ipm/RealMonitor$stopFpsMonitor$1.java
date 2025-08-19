package com.ss.android.ugc.aweme.shortvideo.performance.ipm;

import X.C1349390l6s;
import X.C2311171FRw;
import X.InterfaceC2311201FRz;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RealMonitor$stopFpsMonitor$1 implements InterfaceC2311201FRz {
    public final /* synthetic */ String LIZ;

    @Override // X.InterfaceC2311201FRz
    public final void LIZIZ() {
    }

    public RealMonitor$stopFpsMonitor$1(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC2311201FRz
    public final void LIZ(C1349390l6s scene, C2311171FRw fpsInfo) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
        IPM.LIZ.LIZ(0L, this.LIZ, new ALambdaS934S0100000_50(fpsInfo, 218));
    }
}
