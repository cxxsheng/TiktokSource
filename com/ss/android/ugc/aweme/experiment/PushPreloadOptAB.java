package com.ss.android.ugc.aweme.experiment;

import X.C01HU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("cold_start_push_preload_opt")
/* loaded from: classes.dex */
public final class PushPreloadOptAB {

    @Group(isDefault = true, value = "默认配置")
    public static final C01HU LIZ = new C01HU();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PushPreloadOptAB$config$2) new Function0<C01HU>() { // from class: com.ss.android.ugc.aweme.experiment.PushPreloadOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01HU invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C01HU c01hu = PushPreloadOptAB.LIZ;
                C01HU c01hu2 = (C01HU) aBManager.getValueSafely(true, "cold_start_push_preload_opt", 31744, C01HU.class, c01hu);
                if (c01hu2 == null) {
                    C01HU c01hu3 = PushPreloadOptAB.LIZ;
                    return c01hu;
                }
                return c01hu2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PushPreloadOptAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                C01HU c01hu4 = PushPreloadOptAB.LIZ;
                return PushPreloadOptAB.LIZ;
            }
        }
    });
}
