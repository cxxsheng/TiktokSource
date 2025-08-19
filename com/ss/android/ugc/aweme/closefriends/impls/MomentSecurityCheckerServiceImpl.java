package com.ss.android.ugc.aweme.closefriends.impls;

import X.C1339120kqJ;
import X.C1G59;
import X.InterfaceC1769720w2p;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS86S1000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentSecurityCheckerServiceImpl implements InterfaceC1769720w2p {
    public static final MomentSecurityCheckerServiceImpl LIZ = new MomentSecurityCheckerServiceImpl();

    @Override // X.InterfaceC1769720w2p
    public final void LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // X.InterfaceC1769720w2p
    public final void LIZIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // X.InterfaceC1769720w2p
    public final void LIZJ(String creationId, String msg) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1769720w2p
    public final void LJFF(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // X.InterfaceC1769720w2p
    public final void LJI(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // X.InterfaceC1769720w2p
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1769720w2p
    public final void LIZLLL(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(",  isClose: ");
        sb.append(z);
        C1G59.LJIILJJIL(c1339120kqJ, "NowCameraPageLeakCheck", StringBuilderCache.release(sb));
        if (z) {
            CreativeMonitorExperiment.LJII("tools_security_monitor", new ALambdaS86S1000000_35(msg, 0));
        } else {
            CreativeMonitorExperiment.LJII("tools_security_monitor", new ALambdaS86S1000000_35(msg, 1));
        }
    }
}
