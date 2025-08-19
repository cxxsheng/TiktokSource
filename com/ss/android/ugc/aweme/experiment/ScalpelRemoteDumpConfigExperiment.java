package com.ss.android.ugc.aweme.experiment;

import X.C962960b3b;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("scalpel_remote_dump_config")
/* loaded from: classes17.dex */
public final class ScalpelRemoteDumpConfigExperiment {

    @Group(isDefault = true)
    public static final C962960b3b LIZ = new C962960b3b(null, 3, 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(468));

    public static C962960b3b LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            C962960b3b c962960b3b = LIZ;
            C962960b3b c962960b3b2 = (C962960b3b) aBManager.getValueSafely(true, "scalpel_remote_dump_config", 31744, C962960b3b.class, c962960b3b);
            if (c962960b3b2 != null) {
                return c962960b3b2;
            }
            return c962960b3b;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sca46", "gsca2rem1dumcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
