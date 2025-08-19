package com.ss.android.ugc.aweme.routemonitor;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("route_lazy_config_exp")
/* loaded from: classes.dex */
public final class RouteLazyConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RouteLazyConfigExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.routemonitor.RouteLazyConfigExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = RouteLazyConfigExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("route_lazy_config_exp", "com/ss/android/ugc/aweme/routemonitor/RouteLazyConfigExp", "default", false));
        }
    });
}
