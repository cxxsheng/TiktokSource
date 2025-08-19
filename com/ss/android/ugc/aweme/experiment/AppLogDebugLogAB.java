package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_debug_log_ab")
/* loaded from: classes.dex */
public final class AppLogDebugLogAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppLogDebugLogAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogDebugLogAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppLogDebugLogAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("applog_debug_log_ab", "com/ss/android/ugc/aweme/experiment/AppLogDebugLogAB", "default", false));
        }
    });
}
