package com.ss.android.ugc.aweme.experiment;

import X.C446701hm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_disable_pull_refresh_list")
/* loaded from: classes.dex */
public final class HpDisablePullRefreshListExp {
    public static final Lazy LIZ;

    static {
        new C446701hm(true, null);
        LIZ = LazyKt__LazyJVMKt.lazy((HpDisablePullRefreshListExp$value$2) new Function0<C446701hm>() { // from class: com.ss.android.ugc.aweme.experiment.HpDisablePullRefreshListExp$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C446701hm invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    Lazy lazy = HpDisablePullRefreshListExp.LIZ;
                    C446701hm c446701hm = (C446701hm) aBManager.getValueSafely(true, "hp_disable_pull_refresh_list", 31744, C446701hm.class, null);
                    if (c446701hm == null) {
                        Lazy lazy2 = HpDisablePullRefreshListExp.LIZ;
                        return null;
                    }
                    return c446701hm;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HpDisablePullRefreshListExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Lazy lazy3 = HpDisablePullRefreshListExp.LIZ;
                    return null;
                }
            }
        });
    }
}
