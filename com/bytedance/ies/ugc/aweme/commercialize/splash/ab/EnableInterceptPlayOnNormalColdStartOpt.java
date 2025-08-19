package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_intercept_play_on_normal_cold_start")
/* loaded from: classes.dex */
public final class EnableInterceptPlayOnNormalColdStartOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnableInterceptPlayOnNormalColdStartOpt$config$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableInterceptPlayOnNormalColdStartOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = EnableInterceptPlayOnNormalColdStartOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_intercept_play_on_normal_cold_start", "com/bytedance/ies/ugc/aweme/commercialize/splash/ab/EnableInterceptPlayOnNormalColdStartOpt", "default", false));
        }
    });
}
