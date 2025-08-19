package com.ss.android.ugc.aweme.fps;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fps_sample_opt_v2_ai")
/* loaded from: classes.dex */
public final class FpsSampleV2AiAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FpsSampleV2AiAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.fps.FpsSampleV2AiAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FpsSampleV2AiAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("fps_sample_opt_v2_ai", "com/ss/android/ugc/aweme/fps/FpsSampleV2AiAB", "default", false));
        }
    });
}
