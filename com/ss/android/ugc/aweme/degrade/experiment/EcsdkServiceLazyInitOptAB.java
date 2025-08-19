package com.ss.android.ugc.aweme.degrade.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ecsdk_service_lazy_opt")
/* loaded from: classes.dex */
public final class EcsdkServiceLazyInitOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EcsdkServiceLazyInitOptAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.EcsdkServiceLazyInitOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = EcsdkServiceLazyInitOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("ecsdk_service_lazy_opt", "com/ss/android/ugc/aweme/degrade/experiment/EcsdkServiceLazyInitOptAB", "ExpGroup1", false));
        }
    });
}
