package com.ss.android.ugc.aweme.smartrouter;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("open_smartrouter_add_interceptor_opt")
/* loaded from: classes.dex */
public final class SmartRouterAddInterceptorOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SmartRouterAddInterceptorOptExp$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.smartrouter.SmartRouterAddInterceptorOptExp$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = SmartRouterAddInterceptorOptExp.LIZ;
                zLIZ = c385001UvLJ.LIZ("open_smartrouter_add_interceptor_opt", "com/ss/android/ugc/aweme/smartrouter/SmartRouterAddInterceptorOptExp", "ExpGroup1", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.smartrouter.SmartRouterAddInterceptorOptExp$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
