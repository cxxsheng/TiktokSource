package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.DisableDoubleColumnExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ABKey("general_search_layout_type")
/* loaded from: classes.dex */
public final class MixMultiColumnExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MixMultiColumnExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment$config$2
        /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            boolean z = true;
            int i = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "general_search_layout_type", 31744, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.MixMultiColumnExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                intValue = 0;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (DisableDoubleColumnExperiment.LIZ() != 1) {
                z = false;
            }
            if (!z) {
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (LIZ() != 2 && LIZ() != 3 && LIZ() != 4) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        LIZ();
        if (LIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (LIZ() == 4) {
            z4 = true;
        }
        LJ = z4;
    }
}
