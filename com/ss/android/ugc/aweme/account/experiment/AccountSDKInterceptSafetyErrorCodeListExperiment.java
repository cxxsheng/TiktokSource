package com.ss.android.ugc.aweme.account.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("account_sdk_intercept_safety_error_code_list")
/* loaded from: classes.dex */
public final class AccountSDKInterceptSafetyErrorCodeListExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final int[] LIZ = {1104, 1105, 1108, 1049, 2054, 2055, 2068, 2105, 2157, 7, 2156, 2079, 2080, 2124, 2001, 2063, 2030, 2122, 2046, 2139, 2148, 1454, 4023, 2171, 2172, 2173, 2003, 2028, 1091, 1093, 1468};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AccountSDKInterceptSafetyErrorCodeListExperiment$interceptErrorCodeList$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptSafetyErrorCodeListExperiment$interceptErrorCodeList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            int[] iArr = AccountSDKInterceptSafetyErrorCodeListExperiment.LIZ;
            int[] iArr2 = (int[]) c385001UvLJ.LJII("account_sdk_intercept_safety_error_code_list", "com/ss/android/ugc/aweme/account/experiment/AccountSDKInterceptSafetyErrorCodeListExperiment", int[].class, iArr, "default");
            if (iArr2 != null) {
                return iArr2;
            }
            return iArr;
        }
    });
}
