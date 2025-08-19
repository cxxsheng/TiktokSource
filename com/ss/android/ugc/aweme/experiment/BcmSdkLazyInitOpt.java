package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import X.C709802j7;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bcm_sdk_lazy_init_opt")
/* loaded from: classes.dex */
public final class BcmSdkLazyInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BcmSdkLazyInitOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (C709802j7.LIZIZ()) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = BcmSdkLazyInitOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "bcm_sdk_lazy_init_opt", "com/ss/android/ugc/aweme/experiment/BcmSdkLazyInitOpt", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BcmSdkLazyInitOpt$lazyInit$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt$lazyInit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if ((((Number) BcmSdkLazyInitOpt.LIZ.getValue()).intValue() & 1) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BcmSdkLazyInitOpt$lazyRegisterBridge$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt$lazyRegisterBridge$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if ((((Number) BcmSdkLazyInitOpt.LIZ.getValue()).intValue() & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
