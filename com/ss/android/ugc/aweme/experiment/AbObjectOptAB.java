package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ab_json_opt")
/* loaded from: classes.dex */
public final class AbObjectOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AbObjectOptAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AbObjectOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            try {
                i = Keva.getRepo("ab_repo_cold_boot").getInt("ab_json_opt", 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AbObjectOptAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(i);
        }
    });
}
