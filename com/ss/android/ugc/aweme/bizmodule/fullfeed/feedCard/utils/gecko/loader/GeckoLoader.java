package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.loader;

import O.O;
import X.C1148210fsO;
import X.C1540760q5X;
import X.InterfaceC1148070fsA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GeckoLoader implements InterfaceC1148070fsA {
    public final String LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1148070fsA
    public final void release() {
        try {
            ((C1540760q5X) this.LIZIZ.getValue()).LJFF();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.loa.GeckoLoader", "rel", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("GeckoLoader", O.C("release error: ", e.getMessage()));
        }
    }

    public GeckoLoader(String mChannel) {
        Intrinsics.checkNotNullParameter(mChannel, "mChannel");
        this.LIZ = mChannel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 126));
    }

    @Override // X.InterfaceC1148070fsA
    public final String LIZIZ(String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            return ((C1540760q5X) this.LIZIZ.getValue()).LIZIZ(C1148210fsO.LIZIZ(this.LIZ, relativePath));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.loa.GeckoLoader", "getAbsolutePath", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1148070fsA
    public final boolean LIZ(String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        boolean z = false;
        try {
            String strLIZIZ = ((C1540760q5X) this.LIZIZ.getValue()).LIZIZ(C1148210fsO.LIZIZ(this.LIZ, relativePath));
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                z = true;
            }
            z = !z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.loa.GeckoLoader", "exist", "java/lang/Exception", ProfileManager.VERSION);
        }
        CrashlyticsWrapper.log("GeckoLoader", "file " + relativePath + " exist: " + z);
        return z;
    }
}
