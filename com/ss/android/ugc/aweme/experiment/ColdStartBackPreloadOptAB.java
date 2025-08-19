package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import X.C5838029h;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("cold_start_back_preload_ab_v3")
/* loaded from: classes.dex */
public final class ColdStartBackPreloadOptAB {

    @Group(isDefault = true, value = "默认配置")
    public static final C5838029h LIZ = new C5838029h();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<C5838029h>() { // from class: com.ss.android.ugc.aweme.experiment.ColdStartBackPreloadOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C5838029h invoke() {
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                C5838029h c5838029h = ColdStartBackPreloadOptAB.LIZ;
                C5838029h c5838029h2 = (C5838029h) c385001UvLJ.LJII("cold_start_back_preload_ab_v3", "com/ss/android/ugc/aweme/experiment/ColdStartBackPreloadOptAB", C5838029h.class, c5838029h, "ExpGroup2");
                if (c5838029h2 != null) {
                    return c5838029h2;
                }
                return c5838029h;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.ColdStartBackPreloadOptAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                return ColdStartBackPreloadOptAB.LIZ;
            }
        }
    });
}
