package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("apm_fps_Listener")
/* loaded from: classes.dex */
public final class FpsListenerOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FpsListenerOptAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FpsListenerOptAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FpsListenerOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("apm_fps_Listener", "com/ss/android/ugc/aweme/experiment/FpsListenerOptAB", "default", false));
        }
    });
}
