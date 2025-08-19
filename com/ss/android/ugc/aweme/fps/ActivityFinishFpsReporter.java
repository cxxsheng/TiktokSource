package com.ss.android.ugc.aweme.fps;

import X.C1289640jYV;
import X.C1IK2;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.fps.ActivityFinishFpsReporter;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ActivityFinishFpsReporter {
    public static String LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static int LIZLLL;
    public static final C1IK2 LJ = new C1289640jYV() { // from class: X.1IK2
        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onStop(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            ActivityFinishFpsReporter.LIZIZ = false;
            ActivityFinishFpsReporter.LIZ = null;
            ActivityFinishFpsReporter.LIZJ = false;
            ActivityFinishFpsReporter.LIZLLL = 0;
        }

        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onSampleDismiss(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            IFpsMonitorListener.DefaultImpls.onSampleDismiss(this, type);
            ActivityFinishFpsReporter.LIZIZ = false;
            ActivityFinishFpsReporter.LIZ = null;
            ActivityFinishFpsReporter.LIZJ = false;
            ActivityFinishFpsReporter.LIZLLL = 0;
        }
    };

    public static void LIZ(Activity finishActivity, Map map) {
        Intrinsics.checkNotNullParameter(finishActivity, "finishActivity");
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        if (!LIZJ) {
            AppMonitor.INSTANCE.getActivityStartedOb().subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS412S0000000_52.get$arr$(37), 46));
            LIZJ = true;
        }
        RealFpsMonitor realFpsMonitorLJI = FpsMonitorFactory.Companion.create("activity_finish").LJI(map);
        realFpsMonitorLJI.LIZ(finishActivity.getClass().getSimpleName(), "from_activity");
        realFpsMonitorLJI.setMonitorListener(LJ);
        realFpsMonitorLJI.LJIIIIZZ(((Number) ActivityFinishFpsMonitorDuration.LIZ.getValue()).longValue());
    }
}
