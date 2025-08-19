package com.ss.android.ugc.aweme.entertainment.basement.apm;

import X.C1281950jM6;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EntertainmentApm {
    public static C1281950jM6 LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(209));

    public static void LIZIZ(ApmLifeState life) {
        Intrinsics.checkNotNullParameter(life, "life");
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String strName = life.name();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strName);
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
    }

    public static void LIZ(ApmLifeState life) {
        Intrinsics.checkNotNullParameter(life, "life");
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String strName = life.name();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(strName);
        if (fpsMonitorLIZ == null) {
            fpsMonitorLIZ = companion.create(life.name());
        }
        fpsMonitorLIZ.LIZ("playlet", "event_type");
        fpsMonitorLIZ.LJIIIIZZ(PageSessionHandleDelay.DEFAULT);
    }
}
