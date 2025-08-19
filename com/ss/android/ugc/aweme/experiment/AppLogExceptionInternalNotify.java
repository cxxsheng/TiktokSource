package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_exception_internal_notify")
/* loaded from: classes.dex */
public final class AppLogExceptionInternalNotify {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppLogExceptionInternalNotify$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogExceptionInternalNotify$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppLogExceptionInternalNotify.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("applog_exception_internal_notify", "com/ss/android/ugc/aweme/experiment/AppLogExceptionInternalNotify", "default", false));
        }
    });
}
