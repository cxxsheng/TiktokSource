package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import X.C709802j7;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ecom_sdk_lazy_init_opt")
/* loaded from: classes.dex */
public final class EcomSdkLazyInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EcomSdkLazyInitOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.EcomSdkLazyInitOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (C709802j7.LIZIZ()) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = EcomSdkLazyInitOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "ecom_sdk_lazy_init_opt", "com/ss/android/ugc/aweme/experiment/EcomSdkLazyInitOpt", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EcomSdkLazyInitOpt$lazyInit$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.EcomSdkLazyInitOpt$lazyInit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if ((((Number) EcomSdkLazyInitOpt.LIZ.getValue()).intValue() & 1) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((EcomSdkLazyInitOpt$lazyRegisterBridge$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.EcomSdkLazyInitOpt$lazyRegisterBridge$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if ((((Number) EcomSdkLazyInitOpt.LIZ.getValue()).intValue() & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
