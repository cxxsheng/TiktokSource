package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent;

import X.C2195171Aoy;
import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class VideoEventContext {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(203));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(230));

    public final C2195171Aoy LIZ() {
        return (C2195171Aoy) this.LIZIZ.getValue();
    }

    public final GlobalInfo LIZIZ() {
        return (GlobalInfo) this.LIZ.getValue();
    }

    public final void LIZLLL() {
        LIZ().LIZ.LIZ = SystemClock.uptimeMillis();
    }

    public final long LIZJ(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis() - LIZ().LIZ.LIZ;
        if (100 <= jUptimeMillis && jUptimeMillis < 86400000) {
            LIZ().LIZ.getClass();
            LIZ().LIZ.LIZIZ = jUptimeMillis;
            LIZ().LIZLLL += jUptimeMillis;
            if (z) {
                LIZ().LIZJ += jUptimeMillis;
            } else {
                LIZ().LIZIZ += jUptimeMillis;
            }
        } else {
            LIZ().LIZ.getClass();
            LIZ().LIZ.LIZIZ = 0L;
        }
        LIZLLL();
        return jUptimeMillis;
    }
}
