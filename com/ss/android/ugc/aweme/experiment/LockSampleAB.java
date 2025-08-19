package com.ss.android.ugc.aweme.experiment;

import X.C1283270jOE;
import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lock_sample_switch")
/* loaded from: classes.dex */
public final class LockSampleAB {

    @Group(english = "default", isDefault = true, value = "默认值")
    public static final C1283270jOE LIZ = new C1283270jOE();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LockSampleAB$config$2) new Function0<C1283270jOE>() { // from class: com.ss.android.ugc.aweme.experiment.LockSampleAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1283270jOE invoke() {
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                C1283270jOE c1283270jOE = LockSampleAB.LIZ;
                C1283270jOE c1283270jOE2 = (C1283270jOE) c385001UvLJ.LJII("lock_sample_switch", "com/ss/android/ugc/aweme/experiment/LockSampleAB", C1283270jOE.class, c1283270jOE, "ExpGroup2");
                if (c1283270jOE2 == null) {
                    C1283270jOE c1283270jOE3 = LockSampleAB.LIZ;
                    return c1283270jOE;
                }
                return c1283270jOE2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.LockSampleAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                C1283270jOE c1283270jOE4 = LockSampleAB.LIZ;
                return LockSampleAB.LIZ;
            }
        }
    });

    public static final C1283270jOE LIZ() {
        return (C1283270jOE) LIZIZ.getValue();
    }
}
