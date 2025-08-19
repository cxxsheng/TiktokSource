package com.ss.android.ugc.aweme.experiment;

import X.C0UOQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("scalpel_perf_config")
/* loaded from: classes13.dex */
public final class ScalpelPerfConfigExperiment {

    @Group(isDefault = true)
    public static final C0UOQ LIZ = new C0UOQ(true, true, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(499));

    public static C0UOQ LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            C0UOQ c0uoq = LIZ;
            C0UOQ c0uoq2 = (C0UOQ) aBManager.getValueSafely(true, "scalpel_perf_config", 31744, C0UOQ.class, c0uoq);
            if (c0uoq2 != null) {
                return c0uoq2;
            }
            return c0uoq;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sca48", "gsca2per2con", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
