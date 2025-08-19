package com.ss.android.ugc.aweme.search.tasks;

import X.C0ZC8;
import X.C1162690gFk;
import X.C1162700gFl;
import X.C1168860gPh;
import X.C1168870gPi;
import X.C1169800gRD;
import X.C1169960gRT;
import X.C335701Bw;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchTaskRegistry implements TaskRegistry {
    public static volatile SearchTaskRegistry LIZ;

    public static SearchTaskRegistry LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchTaskRegistry.class) {
                if (LIZ == null) {
                    LIZ = new SearchTaskRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.tasks.TaskRegistry
    public final void LIZ(C1169800gRD ts) {
        Intrinsics.checkNotNullParameter(ts, "ts");
        if (SearchStartupPerfOptExperiment.LIZJ) {
            ts.LIZJ.LJ = C335701Bw.LIZ;
            C0ZC8 scene = C1169960gRT.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            C1168860gPh c1168860gPh = new C1168860gPh(scene, ts);
            c1168860gPh.LIZLLL(AFLambdaS379S0000000_21.get$arr$(107));
            C1162690gFk c1162690gFk = new C1162690gFk();
            C1168870gPi c1168870gPi = c1168860gPh.LIZLLL;
            c1168870gPi.getClass();
            c1168870gPi.LIZ.add(c1162690gFk);
            C1162700gFl c1162700gFl = new C1162700gFl();
            C1168870gPi c1168870gPi2 = c1168860gPh.LIZLLL;
            c1168870gPi2.getClass();
            c1168870gPi2.LIZ.add(c1162700gFl);
            c1168860gPh.LIZ();
            C0ZC8 scene2 = C1169960gRT.LIZIZ;
            Intrinsics.checkNotNullParameter(scene2, "scene");
            C1168860gPh c1168860gPh2 = new C1168860gPh(scene2, ts);
            c1168860gPh2.LIZJ(AFLambdaS384S0000000_26.get$arr$(97));
            c1168860gPh2.LIZLLL(AFLambdaS384S0000000_26.get$arr$(98));
            c1168860gPh2.LIZ();
        }
        C0ZC8 scene3 = C1169960gRT.LIZIZ;
        ts.getClass();
        Intrinsics.checkNotNullParameter(scene3, "scene");
        C1168860gPh c1168860gPh3 = new C1168860gPh(scene3, ts);
        c1168860gPh3.LIZLLL(AFLambdaS384S0000000_26.get$arr$(99));
        c1168860gPh3.LIZ();
        C1168860gPh c1168860gPh4 = new C1168860gPh(scene3, ts);
        c1168860gPh4.LIZJ(AFLambdaS384S0000000_26.get$arr$(100));
        c1168860gPh4.LIZ();
    }
}
