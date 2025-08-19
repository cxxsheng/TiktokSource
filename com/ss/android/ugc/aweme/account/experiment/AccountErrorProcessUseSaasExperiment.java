package com.ss.android.ugc.aweme.account.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("account_error_process_use_saas")
/* loaded from: classes.dex */
public final class AccountErrorProcessUseSaasExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AccountErrorProcessUseSaasExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.account.experiment.AccountErrorProcessUseSaasExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AccountErrorProcessUseSaasExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "account_error_process_use_saas", "com/ss/android/ugc/aweme/account/experiment/AccountErrorProcessUseSaasExperiment", "default"));
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }
}
