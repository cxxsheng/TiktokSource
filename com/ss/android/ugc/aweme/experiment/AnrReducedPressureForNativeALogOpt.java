package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("AnrReducedPressureForNativeALogOpt")
/* loaded from: classes.dex */
public final class AnrReducedPressureForNativeALogOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AnrReducedPressureForNativeALogOpt$enableAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AnrReducedPressureForNativeALogOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("AnrReducedPressureForNativeALogOpt", "com/ss/android/ugc/aweme/experiment/AnrReducedPressureForNativeALogOpt", "default", false));
        }
    });
}
