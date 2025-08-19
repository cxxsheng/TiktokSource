package com.ss.android.ugc.aweme.routemonitor;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("route_manager_init_async_opt")
/* loaded from: classes.dex */
public final class RouteManagerInitAsyncOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RouteManagerInitAsyncOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.routemonitor.RouteManagerInitAsyncOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (((Boolean) RouteLazyConfigExp.LIZ.getValue()).booleanValue()) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = RouteManagerInitAsyncOpt.LIZ;
                if (c385001UvLJ.LIZ("route_manager_init_async_opt", "com/ss/android/ugc/aweme/routemonitor/RouteManagerInitAsyncOpt", "default", false)) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    });
}
