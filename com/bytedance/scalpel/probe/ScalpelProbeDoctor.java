package com.bytedance.scalpel.probe;

import X.C0ITO;
import X.C1275210jBE;
import X.C1275240jBH;
import X.C1275250jBI;
import X.C1275270jBK;
import X.InterfaceC1275280jBL;
import X.InterfaceC1275290jBM;
import Y.ARunnableS160S0200000_27;
import Y.ARunnableS363S0100000_27;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelProbeDoctor {
    public static InterfaceC1275280jBL LIZIZ;
    public static boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(242));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(241));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(ReportExperiment.MASK_REPORT));

    public static void LIZ(C1275240jBH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZJ) {
            return;
        }
        event.LIZJ = System.currentTimeMillis();
        SystemClock.uptimeMillis();
        ((ConcurrentHashMap) LIZLLL.getValue()).put(event, event);
        if (event instanceof C1275270jBK) {
            C0ITO.LIZ.LIZ().postDelayed(new ARunnableS363S0100000_27(event, 102), ((C1275270jBK) event).LJIIJJI);
        }
    }

    public static void LIZIZ(C1275240jBH event) {
        C1275210jBE c1275210jBELIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZJ && ((ConcurrentHashMap) LIZLLL.getValue()).remove(event) != null) {
            event.LIZLLL = System.currentTimeMillis();
            SystemClock.uptimeMillis();
            if (event.LJFF) {
                Lazy lazy = SpecialProbeConfig.LIZ;
                InterfaceC1275280jBL interfaceC1275280jBL = LIZIZ;
                if (interfaceC1275280jBL != null) {
                    c1275210jBELIZIZ = interfaceC1275280jBL.LIZIZ();
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    throw null;
                }
            } else {
                Lazy lazy2 = SpecialProbeConfig.LIZ;
                String probeEventName = event.LIZ;
                Intrinsics.checkNotNullParameter(probeEventName, "probeEventName");
                c1275210jBELIZIZ = (C1275210jBE) ((ConcurrentHashMap) SpecialProbeConfig.LIZ.getValue()).get(probeEventName);
            }
            if (c1275210jBELIZIZ == null) {
                ((InterfaceC1275290jBM) LIZ.getValue()).LIZ(event);
                return;
            }
            event.LJIIJ = true;
            if (event.LJI) {
                if (event.LJ.LIZ(Integer.valueOf(c1275210jBELIZIZ.LIZIZ), Long.valueOf(event.LIZLLL - event.LIZJ))) {
                    C0ITO.LIZ.LIZ().post(new ARunnableS160S0200000_27(event, c1275210jBELIZIZ, 38));
                    return;
                } else {
                    ((InterfaceC1275290jBM) LIZ.getValue()).LIZIZ(event, c1275210jBELIZIZ, false);
                    C1275250jBI.LIZ(event);
                    return;
                }
            }
            if (event.LJ.LIZ(Integer.valueOf(c1275210jBELIZIZ.LIZ), Integer.valueOf(event.LJIIIIZZ))) {
                C0ITO.LIZ.LIZ().post(new ARunnableS160S0200000_27(event, c1275210jBELIZIZ, 39));
            } else {
                ((InterfaceC1275290jBM) LIZ.getValue()).LIZIZ(event, c1275210jBELIZIZ, false);
                C1275250jBI.LIZ(event);
            }
        }
    }
}
