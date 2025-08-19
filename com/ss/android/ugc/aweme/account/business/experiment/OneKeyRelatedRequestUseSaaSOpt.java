package com.ss.android.ugc.aweme.account.business.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("account_one_key_related_request_use_saas")
/* loaded from: classes.dex */
public final class OneKeyRelatedRequestUseSaaSOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.account.business.experiment.OneKeyRelatedRequestUseSaaSOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = OneKeyRelatedRequestUseSaaSOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "account_one_key_related_request_use_saas", "com/ss/android/ugc/aweme/account/business/experiment/OneKeyRelatedRequestUseSaaSOpt", "ExpGroup1"));
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
