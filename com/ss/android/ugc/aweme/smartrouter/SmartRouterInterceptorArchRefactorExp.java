package com.ss.android.ugc.aweme.smartrouter;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("open_smartrouter_interceptor_architecture_refactor")
/* loaded from: classes.dex */
public final class SmartRouterInterceptorArchRefactorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SmartRouterInterceptorArchRefactorExp$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.smartrouter.SmartRouterInterceptorArchRefactorExp$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = SmartRouterInterceptorArchRefactorExp.LIZ;
                zLIZ = c385001UvLJ.LIZ("open_smartrouter_interceptor_architecture_refactor", "com/ss/android/ugc/aweme/smartrouter/SmartRouterInterceptorArchRefactorExp", "ExpGroup1", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.smartrouter.SmartRouterInterceptorArchRefactorExp$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
