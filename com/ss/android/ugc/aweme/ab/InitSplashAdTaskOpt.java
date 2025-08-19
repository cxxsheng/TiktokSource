package com.ss.android.ugc.aweme.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("init_splash_ad_task_opt")
/* loaded from: classes.dex */
public final class InitSplashAdTaskOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InitSplashAdTaskOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.InitSplashAdTaskOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = InitSplashAdTaskOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("init_splash_ad_task_opt", "com/ss/android/ugc/aweme/ab/InitSplashAdTaskOpt", "ExpGroup1", false));
        }
    });
}
