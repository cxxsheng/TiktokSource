package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("jato_view_obs_opt_flags")
/* loaded from: classes.dex */
public final class ViewObserverOptFlagsAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ViewObserverOptFlagsAB$enableFlags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ViewObserverOptFlagsAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "jato_view_obs_opt_flags", "com/ss/android/ugc/aweme/experiment/ViewObserverOptFlagsAB", "default"));
        }
    });
}
