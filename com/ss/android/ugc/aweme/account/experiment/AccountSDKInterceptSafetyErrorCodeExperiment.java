package com.ss.android.ugc.aweme.account.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("account_sdk_intercept_safety_error_code_ability")
/* loaded from: classes.dex */
public final class AccountSDKInterceptSafetyErrorCodeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AccountSDKInterceptSafetyErrorCodeExperiment$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptSafetyErrorCodeExperiment$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AccountSDKInterceptSafetyErrorCodeExperiment.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "account_sdk_intercept_safety_error_code_ability", "com/ss/android/ugc/aweme/account/experiment/AccountSDKInterceptSafetyErrorCodeExperiment", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
