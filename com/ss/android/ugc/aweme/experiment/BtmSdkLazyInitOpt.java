package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import X.C709802j7;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("btm_sdk_lazy_init_opt")
/* loaded from: classes.dex */
public final class BtmSdkLazyInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BtmSdkLazyInitOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BtmSdkLazyInitOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (C709802j7.LIZIZ()) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = BtmSdkLazyInitOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "btm_sdk_lazy_init_opt", "com/ss/android/ugc/aweme/experiment/BtmSdkLazyInitOpt", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BtmSdkLazyInitOpt$lazyInit$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BtmSdkLazyInitOpt$lazyInit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if ((((Number) BtmSdkLazyInitOpt.LIZ.getValue()).intValue() & 1) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BtmSdkLazyInitOpt$lazyRegisterBridge$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.BtmSdkLazyInitOpt$lazyRegisterBridge$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if ((((Number) BtmSdkLazyInitOpt.LIZ.getValue()).intValue() & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
